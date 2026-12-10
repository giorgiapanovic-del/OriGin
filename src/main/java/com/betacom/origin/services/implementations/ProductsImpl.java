package com.betacom.origin.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.betacom.origin.DTO.input.ProductsReq;
import com.betacom.origin.DTO.output.ProductsRes;
import com.betacom.origin.mapper.ProductsMap;
import com.betacom.origin.models.Products;
import com.betacom.origin.repositories.IProductsRepository;
import com.betacom.origin.services.interfaces.IProductsService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Service
public class ProductsImpl implements IProductsService {

    private final IProductsRepository productsRepository;

    @Transactional
    @Override
    public void create(ProductsReq req) throws Exception {

        log.debug("create product {}", req);

        Products product = new Products();

        product.setName(req.getName());
        product.setDescription(req.getDescription());
        product.setImageUrl(req.getImageUrl());
        product.setPrice(req.getPrice());
        product.setProductType(req.getProductType());

        product.setIsActive(
            req.getIsActive() != null ? req.getIsActive() : true
        );

        product.setIsFeatured(
            req.getIsFeatured() != null ? req.getIsFeatured() : false
        );

        product.setStockQuantity(
            req.getStockQuantity() != null ? req.getStockQuantity() : 0
        );

        productsRepository.save(product);
    }

    @Transactional
    @Override
    public void update(ProductsReq req) throws Exception {

        log.debug("update product {}", req.getId());

        Products product = productsRepository.findById(req.getId())
                .orElseThrow(() -> new Exception("Product not found"));

        if (req.getName() != null)
            product.setName(req.getName());

        if (req.getDescription() != null)
            product.setDescription(req.getDescription());

        if (req.getImageUrl() != null)
            product.setImageUrl(req.getImageUrl());

        if (req.getPrice() != null)
            product.setPrice(req.getPrice());

        if (req.getProductType() != null)
            product.setProductType(req.getProductType());

        if (req.getIsActive() != null)
            product.setIsActive(req.getIsActive());

        if (req.getIsFeatured() != null)
            product.setIsFeatured(req.getIsFeatured());

        if (req.getStockQuantity() != null)
            product.setStockQuantity(req.getStockQuantity());

        productsRepository.save(product);
    }

    @Transactional
    @Override
    public void delete(Integer id) throws Exception {

        log.debug("delete product {}", id);

        Products product = productsRepository.findById(id)
                .orElseThrow(() -> new Exception("Product not found"));

        product.setIsActive(false);

        productsRepository.save(product);
    }

    @Override
    public List<ProductsRes> list() {

        log.debug("list products");

        return ProductsMap.buildProductsRes(
            productsRepository.findAll()
        );
    }

    @Override
    public ProductsRes getById(Integer id) throws Exception {

        log.debug("get product by id {}", id);

        Products product = productsRepository.findById(id)
                .orElseThrow(() -> new Exception("Product not found"));

        return ProductsMap.buildProductsRes(product);
    }

    @Override
    public List<ProductsRes> listActive() {

        log.debug("list active products");

        return ProductsMap.buildProductsRes(
            productsRepository.findAllByIsActiveTrue()
        );
    }

    @Override
    public List<ProductsRes> listFeatured() {

        log.debug("list featured products");

        return ProductsMap.buildProductsRes(
            productsRepository.findAllByIsActiveTrueAndIsFeaturedTrue()
        );
    }

    @Override
    public List<ProductsRes> listByProductType(String productType) {

        log.debug("list products by type {}", productType);

        return ProductsMap.buildProductsRes(
            productsRepository.findAllByProductTypeAndIsActiveTrue(productType)
        );
    }
}