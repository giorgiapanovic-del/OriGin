package com.betacom.origin.services.implementations;

import java.util.List;
import java.nio.charset.StandardCharsets;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.betacom.origin.DTO.input.UserReq;
import com.betacom.origin.DTO.output.UserRes;
import com.betacom.origin.mapper.UserMap;
import com.betacom.origin.models.User;
import com.betacom.origin.repositories.IUserRepository;
import com.betacom.origin.services.interfaces.IUserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserImpl implements IUserService {

    private final IUserRepository usR;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void create(UserReq req) throws Exception {

        log.debug("Creating user");

        if (usR.existsByUserName(req.getUserName())) {
            throw new Exception("Username already exists");
        }

        if (usR.existsByEmail(req.getEmail())) {
            throw new Exception("Email already exists");
        }

        User user = new User();

        user.setUserName(req.getUserName());
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setEmail(req.getEmail());
        user.setBirthDate(req.getBirthDate());
        user.setPassword(encodePassword(req.getPassword()));
        user.setIsActive(true);

        usR.save(user);
    }

    @Override
    public void update(UserReq req) throws Exception {

        log.debug("update {}", req.getId());

        User user = usR.findById(req.getId())
                .orElseThrow(() -> new Exception("User not found"));

        User existingUsername = usR.findByUserName(req.getUserName())
                .orElse(null);

        if (existingUsername != null &&
                !existingUsername.getId().equals(user.getId())) {
            throw new Exception("Username already in use");
        }

        User existingEmail = usR.findByEmail(req.getEmail())
                .orElse(null);

        if (existingEmail != null &&
                !existingEmail.getId().equals(user.getId())) {
            throw new Exception("Email already in use");
        }

        user.setUserName(req.getUserName());
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setEmail(req.getEmail());
        user.setBirthDate(req.getBirthDate());

        if (req.getPassword() != null &&
                !req.getPassword().isBlank()) {
            user.setPassword(encodePassword(req.getPassword()));
        }
        usR.save(user);
    }

    @Override
    public void delete(Integer id) throws Exception {
        log.debug("delete {}", id);
        User user = usR.findById(id)
                .orElseThrow(() -> new Exception("User not found"));
        user.setIsActive(false);
        usR.save(user);       
    }

    @Override
    public List<UserRes> list() {
        log.debug("list");
        List<User> users = usR.findAll();
        return UserMap.buildUserRes(users);
    }

    @Override
    public UserRes getById(Integer id) throws Exception {
        log.debug("getById {}", id);
        User user = usR.findById(id)
                .orElseThrow(() -> new Exception("User not found"));
        return UserMap.buildUserRes(user);
    }

    @Override
    public List<UserRes> listActive() {
        log.debug("listActive");
        List<User> users = usR.findAllByIsActiveTrue();
        return UserMap.buildUserRes(users);
    }

    @Override
    public UserRes getByUserName(String userName) throws Exception {
        log.debug("getByUserName {}", userName);
        User user = usR.findByUserName(userName)
                .orElseThrow(() -> new Exception("User not found"));
        return UserMap.buildUserRes(user);
    }
    private String encodePassword(String password) {
        if (password == null || password.isBlank() || password.length() < 8
                || password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Password must be at least 8 characters and at most 72 UTF-8 bytes");
        }
        return passwordEncoder.encode(password);
    }
}