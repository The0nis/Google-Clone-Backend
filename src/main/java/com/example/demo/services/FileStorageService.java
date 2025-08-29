package com.example.demo.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileStorageService {

    private final String rootDir = "user_files";

    public void saveFile(String username, MultipartFile file) throws IOException {
        Path userDir = Paths.get(rootDir, username);
        Files.createDirectories(userDir);

        Path filePath = userDir.resolve(file.getOriginalFilename());
        file.transferTo(filePath.toFile());
    }
}