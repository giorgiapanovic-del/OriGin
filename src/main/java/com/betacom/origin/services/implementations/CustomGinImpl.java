package com.betacom.origin.services.implementations;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.betacom.origin.DTO.input.CustomGinReq;
import com.betacom.origin.DTO.output.CustomGinRes;
import com.betacom.origin.mapper.CustomGinMap;
import com.betacom.origin.models.CustomGin;
import com.betacom.origin.models.User;
import com.betacom.origin.repositories.ICustomGinRepository;
import com.betacom.origin.repositories.IUserRepository;
import com.betacom.origin.repositories.ICartItemsRepository;
import com.betacom.origin.repositories.IOrderItemsRepository;
import com.betacom.origin.services.interfaces.ICustomGinService;
import com.betacom.origin.services.interfaces.ICustomGinBotanicalService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomGinImpl implements ICustomGinService {

    private final ICustomGinRepository customGinR;
    private final IUserRepository userR;
    private final ICartItemsRepository cartItemsR;
    private final IOrderItemsRepository orderItemsR;
    private final ICustomGinBotanicalService customGinBotanicalS;

    private static final String STATUS_DRAFT = "DRAFT";

    @Transactional(rollbackOn = Exception.class)
    @Override
    public void create(Integer userId, CustomGinReq req)
            throws Exception {

        log.debug("create custom gin for user {}", userId);

        User user = userR.findById(userId)
                .orElseThrow(() ->
                    new Exception("User not found"));

        if (!Boolean.TRUE.equals(user.getIsActive())) {
            throw new Exception("User is not active");
        }

        CustomGin customGin = new CustomGin();

        customGin.setUser(user);
        customGin.setName(validateName(req.getName()));
        customGin.setStatus(STATUS_DRAFT);

        customGinBotanicalS.updateBotanicals(
                customGin, req.getBotanicals());

        customGinR.save(customGin);
    }

    @Transactional(rollbackOn = Exception.class)
    @Override
    public void update(
            Integer id,
            Integer userId,
            CustomGinReq req) throws Exception {

        log.debug("update custom gin {} for user {}", id, userId);

        CustomGin customGin = findCustomGin(id, userId);

        checkEditable(customGin);

        if (req.getName() != null) {
            customGin.setName(
                validateName(req.getName()));
        }

        if (req.getBotanicals() != null) {
            customGinBotanicalS.updateBotanicals(
                    customGin, req.getBotanicals());
        }

        customGin.setUpdatedAt(OffsetDateTime.now());

        customGinR.save(customGin);
    }

    @Transactional(rollbackOn = Exception.class)
    @Override
    public void delete(Integer id, Integer userId)
            throws Exception {

        log.debug("delete custom gin {} for user {}", id, userId);

        CustomGin customGin = findCustomGin(id, userId);

        checkEditable(customGin);

        customGinR.delete(customGin);
    }

    @Transactional
    @Override
    public List<CustomGinRes> listByUser(Integer userId) {

        log.debug("list custom gins for user {}", userId);

        return customGinR.findAllByUserId(userId)
                .stream()
                .map(this::buildCustomGinRes)
                .toList();
    }

    @Transactional
    @Override
    public List<CustomGinRes> listByUserAndStatus(
            Integer userId, String status) {

        log.debug("list custom gins for user {} and status {}",
                userId, status);

        if (status == null || status.isBlank()) {
            return listByUser(userId);
        }

        return customGinR.findAllByUserIdAndStatus(
                    userId,
                    status.trim().toUpperCase(Locale.ROOT))
                .stream()
                .map(this::buildCustomGinRes)
                .toList();
    }

    @Transactional
    @Override
    public CustomGinRes getById(Integer id, Integer userId)
            throws Exception {

        log.debug("get custom gin {} for user {}", id, userId);

        return buildCustomGinRes(
                findCustomGin(id, userId));
    }

    private CustomGin findCustomGin(
            Integer id, Integer userId) throws Exception {

        if (id == null || userId == null) {
            throw new Exception("Custom gin and user IDs are required");
        }

        return customGinR.findByIdAndUser_Id(id, userId)
                .orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.NOT_FOUND, "Custom gin not found"));
    }

    private String validateName(String name)
            throws Exception {

        if (name == null || name.isBlank()) {
            throw new Exception(
                "Custom gin name is required");
        }

        if (name.trim().length() > 100) {
            throw new Exception(
                "Custom gin name cannot exceed 100 characters");
        }

        return name.trim();
    }

    private void checkEditable(CustomGin customGin)
            throws Exception {

        if (!STATUS_DRAFT.equals(customGin.getStatus())) {
            throw new Exception(
                "Only draft custom gins can be modified or deleted");
        }

        if (cartItemsR.existsByCustomGin_Id(
                customGin.getId())) {

            throw new Exception(
                "Custom gin is currently in a cart");
        }

        if (orderItemsR.existsByCustomGin_Id(
                customGin.getId())) {

            throw new Exception(
                "Custom gin is associated with an order");
        }
    }

    private CustomGinRes buildCustomGinRes(
            CustomGin customGin) {

        return CustomGinMap.buildCustomGinsRes(
                customGin, customGin.getBotanicals());
    }
}