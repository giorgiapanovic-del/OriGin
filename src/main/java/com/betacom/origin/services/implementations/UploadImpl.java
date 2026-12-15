package com.betacom.origin.services.implementations;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.betacom.origin.models.Botanicals;
import com.betacom.origin.repositories.IBotanicalsRepository;
import com.betacom.origin.services.interfaces.IUploadService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UploadImpl implements IUploadService {

    private final Path uploadPath;
    private final IBotanicalsRepository botanicalsRepo;

    public UploadImpl(@Value("${app.upload.dir:uploads}") String uploadDir,
                      IBotanicalsRepository botanicalsRepo) {
        this.uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
        this.botanicalsRepo = botanicalsRepo;
        init();
    }

    private void init() {
        try {
            if (Files.notExists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
        } catch (IOException e) {
            throw new RuntimeException("upload_invalid_create");
        }
    }

    @Override
    @Transactional
    public String saveImage(MultipartFile file, Integer id) throws Exception {
        log.debug("saveImage per botanica id: {}", id);

        Assert.isTrue(!file.isEmpty(), () -> "upload_empty");

        Botanicals botanical = botanicalsRepo.findById(id)
                .orElseThrow(() -> new Exception("Botanical not found"));

        String uniqueName = buildFileName(file);
        Path destinationFile = uploadPath.resolve(uniqueName);

        try {
            Files.copy(file.getInputStream(), destinationFile, StandardCopyOption.REPLACE_EXISTING);

            botanical.setImageUrl(uniqueName);
            botanicalsRepo.save(botanical);

        } catch (IOException e) {
            throw new Exception("upload_save_error");
        }
        return uniqueName;
    }

    @Override
    public String buildUrl(String filename) {
        return ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/images/")
                .path(filename)
                .toUriString();
    }

    private String buildFileName(MultipartFile file) {
        String original = file.getOriginalFilename();
        String originalName = (original != null) ? original.trim().replaceAll("\\s+", "_") : "image.jpg";

        String extension = Optional.of(originalName)
                .filter(name -> name.contains("."))
                .map(name -> name.substring(name.lastIndexOf(".")))
                .orElse("");

        String baseName = originalName.contains(".")
                ? originalName.substring(0, originalName.lastIndexOf("."))
                : originalName;

        return baseName + "-" + UUID.randomUUID().toString() + extension;
    }
}
