package com.betacom.origin.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.betacom.origin.DTO.output.HomeRes;
import com.betacom.origin.services.interfaces.IHomeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/home")
@RequiredArgsConstructor
public class HomeController {
	private final IHomeService homeService;

    @GetMapping
    public ResponseEntity<List<HomeRes>> list() {
        return ResponseEntity.ok(homeService.list());
    }
}
