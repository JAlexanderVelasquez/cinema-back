package com.cinema.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
public class StorageService {
    public String upload(MultipartFile file) {
        // Mocking cloud storage upload
        return "https://mock-cloud-storage.com/cinema/" + UUID.randomUUID() + "_" + file.getOriginalFilename();
    }
}
