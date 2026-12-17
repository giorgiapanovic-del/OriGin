package com.betacom.origin.DTO.output;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class HomeRes {

    private Long id;
    private String name;
    private String imageUrl;
    private String description;
}