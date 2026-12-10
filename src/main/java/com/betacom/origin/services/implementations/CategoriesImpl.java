package com.betacom.origin.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.betacom.origin.DTO.input.CategoriesReq;
import com.betacom.origin.DTO.output.CategoriesRes;
import com.betacom.origin.mapper.CategoriesMap;
import com.betacom.origin.models.Categories;
import com.betacom.origin.repositories.ICategoriesRepository;
import com.betacom.origin.services.interfaces.ICategoriesService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Service
public class CategoriesImpl implements ICategoriesService {

    private final ICategoriesRepository categoriesRepository;

    @Transactional
    @Override
    public void create(CategoriesReq req) throws Exception {

        log.debug("create category {}", req);

        Categories category = new Categories();

        category.setName(req.getName());
        category.setDescription(req.getDescription());
        category.setDisplayOrder(req.getDisplayOrder());

        category.setIsActive(
            req.getIsActive() != null ? req.getIsActive() : true
        );

        categoriesRepository.save(category);
    }

    @Transactional
    @Override
    public void update(CategoriesReq req) throws Exception {

        log.debug("update category {}", req.getId());

        Categories category = categoriesRepository.findById(req.getId())
                .orElseThrow(() -> new Exception("Category not found"));

        if (req.getName() != null)
            category.setName(req.getName());

        if (req.getDescription() != null)
            category.setDescription(req.getDescription());

        if (req.getDisplayOrder() != null)
            category.setDisplayOrder(req.getDisplayOrder());

        if (req.getIsActive() != null)
            category.setIsActive(req.getIsActive());

        categoriesRepository.save(category);
    }

    @Transactional
    @Override
    public void delete(Integer id) throws Exception {

        log.debug("delete category {}", id);

        Categories category = categoriesRepository.findById(id)
                .orElseThrow(() -> new Exception("Category not found"));

        category.setIsActive(false);

        categoriesRepository.save(category);
    }

    @Override
    public List<CategoriesReq> list() {

        log.debug("list categories");

        List<Categories> categories = categoriesRepository.findAll();

        return categories.stream()
                .map(category -> {
                    CategoriesReq req = new CategoriesReq();
 
                    req.setId(category.getId());
                    req.setName(category.getName());
                    req.setDescription(category.getDescription());
                    req.setDisplayOrder(category.getDisplayOrder());
                    req.setIsActive(category.getIsActive());

                    return req;
                })
                .toList();
    }

    @Override
    public List<CategoriesReq> listActive() {

        log.debug("list active categories");

        List<Categories> categories =
                categoriesRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc();

        return categories.stream()
                .map(category -> {
                    CategoriesReq req = new CategoriesReq();

                    req.setId(category.getId());
                    req.setName(category.getName());
                    req.setDescription(category.getDescription());
                    req.setDisplayOrder(category.getDisplayOrder());
                    req.setIsActive(category.getIsActive());

                    return req;
                })
                .toList();
    }

    @Override
    public CategoriesRes getById(Integer id) throws Exception {

        log.debug("get category by id {}", id);

        Categories category = categoriesRepository.findById(id)
                .orElseThrow(() -> new Exception("Category not found"));

        return CategoriesMap.buildCategoriesRes(category);
    }
}