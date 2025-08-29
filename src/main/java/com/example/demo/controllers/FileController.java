package com.example.demo.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.models.File;
import com.example.demo.services.FileStorageService;

@RestController
@RequestMapping("/api/files")
public class FileController {

    @Autowired
    private FileStorageService fileStorageService;

    @PostMapping("/upload/{username}")
    public String uploadFile(@PathVariable String username, @RequestParam("file") MultipartFile file) {
        try {
            fileStorageService.saveFile(username, file);
            return "File uploaded successfully!";
        } catch (IOException e) {
            return "File upload failed: " + e.getMessage();
        }
    }

    @GetMapping("/{username}/files")
    public List<File> getUserFiles(@PathVariable String username) {
        return null;
        // Logic to fetch files for the user
    }

    @DeleteMapping("/{username}/files/{fileId}")
    public String deleteFile(@PathVariable String username, @PathVariable Long fileId) {
        return username;
        // Logic to delete a file
    }
}