package com.betacom.origin.controllers;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.betacom.origin.DTO.output.ResponseRes;
import com.betacom.origin.services.interfaces.IUploadService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/rest/Upload")
public class UploadController {

    private final IUploadService uploadService;

    @PostMapping(value = "/botanical", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseRes> uploadBotanicalImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam("id") Integer id) throws Exception {

        log.info("Richiesta upload immagine per botanica con ID: {}", id);

        if (file.getContentType() == null || !file.getContentType().startsWith("image/")) {
            throw new Exception("Formato file non valido: sono ammesse solo immagini");
        }

        String savedFileName = uploadService.saveImage(file, id);

        ResponseRes response = ResponseRes.builder()
                .msg(savedFileName)
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/getUrl")
    public ResponseEntity<ResponseRes> getUrl(@RequestParam("filename") String filename) {
        log.info("Richiesta URL immagine per file: {}", filename);

        ResponseRes response = ResponseRes.builder()
                .msg(uploadService.buildUrl(filename))
                .build();

        return ResponseEntity.ok(response);
    }
}
