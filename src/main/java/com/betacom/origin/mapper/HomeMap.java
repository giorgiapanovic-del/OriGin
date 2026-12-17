package com.betacom.origin.mapper;

import java.util.List;

import com.betacom.origin.DTO.output.HomeRes;
import com.betacom.origin.models.Home;

public class HomeMap {

    public static List<HomeRes> buildHomeRes(List<Home> homeList) {
        return homeList.stream()
                .map(HomeMap::buildHomeRes)
                .toList();
    }

    public static HomeRes buildHomeRes(Home home) {
        return HomeRes.builder()
                .id(home.getId())
                .name(home.getName())
                .imageUrl(home.getImageUrl())
                .description(home.getDescription())
                .build();
    }
}