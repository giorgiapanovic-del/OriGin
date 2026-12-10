package com.betacom.origin.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.origin.DTO.input.BotanicalsReq;
import com.betacom.origin.DTO.output.BotanicalsRes;
import com.betacom.origin.mapper.BotanicalsMap;
import com.betacom.origin.models.Botanicals;
import com.betacom.origin.models.Categories;
import com.betacom.origin.repositories.IBotanicalsRepository;
import com.betacom.origin.repositories.ICategoriesRepository;
import com.betacom.origin.services.interfaces.IBotanicalsService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Service
public class BotanicalsImpl implements IBotanicalsService {

    private final IBotanicalsRepository botanicalsRepository;
    private final ICategoriesRepository categoriesRepository;

    @Transactional
    @Override
    public void create(BotanicalsReq req) throws Exception {

        log.debug("create botanical {}", req);

        Categories category = categoriesRepository.findById(req.getCategoryId())
                .orElseThrow(() -> new Exception("Category not found"));

        Botanicals botanical = new Botanicals();

        botanical.setCategory(category);
        botanical.setName(req.getName());
        botanical.setDescription(req.getDescription());
        botanical.setAromaticNotes(req.getAromaticNotes());
        botanical.setExtraPrice(req.getExtraPrice());
        botanical.setImageUrl(req.getImageUrl());

        botanical.setIsAvailable(
            req.getIsAvailable() != null ? req.getIsAvailable() : true
        );

        botanicalsRepository.save(botanical);
    }

    @Transactional
    @Override
    public void update(BotanicalsReq req) throws Exception {

        log.debug("update botanical {}", req.getId());

        Botanicals botanical = botanicalsRepository.findById(req.getId())
                .orElseThrow(() -> new Exception("Botanical not found"));

        if (req.getCategoryId() != null) {

            Categories category = categoriesRepository.findById(req.getCategoryId())
                    .orElseThrow(() -> new Exception("Category not found"));

            botanical.setCategory(category);
        }

        if (req.getName() != null)
            botanical.setName(req.getName());

        if (req.getDescription() != null)
            botanical.setDescription(req.getDescription());

        if (req.getAromaticNotes() != null)
            botanical.setAromaticNotes(req.getAromaticNotes());

        if (req.getExtraPrice() != null)
            botanical.setExtraPrice(req.getExtraPrice());

        if (req.getImageUrl() != null)
            botanical.setImageUrl(req.getImageUrl());

        if (req.getIsAvailable() != null)
            botanical.setIsAvailable(req.getIsAvailable());

        botanicalsRepository.save(botanical);
    }

    @Transactional
    @Override
    public void delete(Integer id) throws Exception {

        log.debug("delete botanical {}", id);

        Botanicals botanical = botanicalsRepository.findById(id)
                .orElseThrow(() -> new Exception("Botanical not found"));

        botanical.setIsAvailable(false);

        botanicalsRepository.save(botanical);
    }

    @Transactional(readOnly = true)
    @Override
    public List<BotanicalsRes> list() {

        log.debug("list botanicals");

        return BotanicalsMap.buildBotanicalsRes(
            botanicalsRepository.findAll()
        );
    }

    @Transactional(readOnly = true)
    @Override
    public List<BotanicalsRes> listAvailable() {

        log.debug("list available botanicals");

        return BotanicalsMap.buildBotanicalsRes(
            botanicalsRepository.findAllByIsAvailableTrue()
        );
    }

    @Transactional(readOnly = true)
    @Override
    public List<BotanicalsRes> listByCategory(Integer categoryId) {

        log.debug("list botanicals by category {}", categoryId);

        return BotanicalsMap.buildBotanicalsRes(
            botanicalsRepository.findAllByCategory_IdAndIsAvailableTrue(categoryId)
        );
    }

    @Transactional(readOnly = true)
    @Override
    public BotanicalsRes getById(Integer id) throws Exception {

        log.debug("get botanical by id {}", id);

        Botanicals botanical = botanicalsRepository.findById(id)
                .orElseThrow(() -> new Exception("Botanical not found"));

        return BotanicalsMap.buildBotanicalsRes(botanical);
    }
}