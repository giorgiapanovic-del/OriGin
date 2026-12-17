package com.betacom.origin.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.origin.DTO.output.HomeRes;
import com.betacom.origin.mapper.HomeMap;
import com.betacom.origin.repositories.IHomeRepository;
import com.betacom.origin.services.interfaces.IHomeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class HomeImpl implements IHomeService{

	private final IHomeRepository homeRepository;

    @Transactional(readOnly = true)
    @Override
    public List<HomeRes> list() {
        log.debug("list home images");

        return HomeMap.buildHomeRes(homeRepository.findAll());
    }
}
