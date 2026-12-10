package com.betacom.origin.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.origin.DTO.input.ProductBotanicalsReq;
import com.betacom.origin.DTO.output.ProductBotanicalsRes;
import com.betacom.origin.mapper.ProductBotanicalsMap;
import com.betacom.origin.models.Botanicals;
import com.betacom.origin.models.ProductBotanicals;
import com.betacom.origin.models.Products;
import com.betacom.origin.repositories.IBotanicalsRepository;
import com.betacom.origin.repositories.IProductBotanicalsRepository;
import com.betacom.origin.repositories.IProductsRepository;
import com.betacom.origin.services.interfaces.IProductBotanicalsService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Service
public class ProductBotanicalsImpl implements IProductBotanicalsService {

    private final IProductBotanicalsRepository productBotanicalsRepository;
    private final IProductsRepository productsRepository;
    private final IBotanicalsRepository botanicalsRepository;

    @Transactional
    @Override
    public void create(ProductBotanicalsReq req) throws Exception {

        log.debug("create product botanical {}", req);

        Products product = productsRepository.findById(req.getProductId())
                .orElseThrow(() -> new Exception("Product not found"));

        Botanicals botanical = botanicalsRepository.findById(req.getBotanicalId())
                .orElseThrow(() -> new Exception("Botanical not found"));

        if (productBotanicalsRepository.existsByProduct_IdAndBotanical_Id(
                req.getProductId(), req.getBotanicalId())) {
            throw new Exception("Product botanical association already exists");
        }

        ProductBotanicals productBotanical = new ProductBotanicals();

        productBotanical.setProduct(product);
        productBotanical.setBotanical(botanical);

        productBotanicalsRepository.save(productBotanical);
    }

    @Transactional
    @Override
    public void update(ProductBotanicalsReq req) throws Exception {

        log.debug("update product botanical {}", req.getId());

        ProductBotanicals productBotanical =
                productBotanicalsRepository.findById(req.getId())
                .orElseThrow(() -> new Exception("Product botanical not found"));

        if (req.getProductId() != null) {

            Products product = productsRepository.findById(req.getProductId())
                    .orElseThrow(() -> new Exception("Product not found"));

            productBotanical.setProduct(product);
        }

        if (req.getBotanicalId() != null) {

            Botanicals botanical = botanicalsRepository.findById(req.getBotanicalId())
                    .orElseThrow(() -> new Exception("Botanical not found"));

            productBotanical.setBotanical(botanical);
        }

        Integer productId = productBotanical.getProduct().getId();
        Integer botanicalId = productBotanical.getBotanical().getId();

        if (productBotanicalsRepository
                .existsByProduct_IdAndBotanical_IdAndIdNot(
                    productId, botanicalId, req.getId())) {
            throw new Exception("Product botanical association already exists");
        }

        productBotanicalsRepository.save(productBotanical);
    }

    @Transactional
    @Override
    public void delete(Integer id) throws Exception {

        log.debug("delete product botanical {}", id);

        ProductBotanicals productBotanical =
                productBotanicalsRepository.findById(id)
                .orElseThrow(() -> new Exception("Product botanical not found"));

        productBotanicalsRepository.delete(productBotanical);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ProductBotanicalsRes> list() {

        log.debug("list product botanicals");

        return ProductBotanicalsMap.buildProductBotanicalsRes(
            productBotanicalsRepository.findAll()
        );
    }

    @Transactional(readOnly = true)
    @Override
    public ProductBotanicalsRes getById(Integer id) throws Exception {

        log.debug("get product botanical by id {}", id);

        ProductBotanicals productBotanical =
                productBotanicalsRepository.findById(id)
                .orElseThrow(() -> new Exception("Product botanical not found"));

        return ProductBotanicalsMap.buildProductBotanicalsRes(productBotanical);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ProductBotanicalsRes> listByProduct(Integer productId) {

        log.debug("list botanicals by product {}", productId);

        return ProductBotanicalsMap.buildProductBotanicalsRes(
            productBotanicalsRepository.findAllByProduct_Id(productId)
        );
    }

    @Transactional(readOnly = true)
    @Override
    public List<ProductBotanicalsRes> listByBotanical(Integer botanicalId) {

        log.debug("list products by botanical {}", botanicalId);

        return ProductBotanicalsMap.buildProductBotanicalsRes(
            productBotanicalsRepository.findAllByBotanical_Id(botanicalId)
        );
    }
}