package com.example.Sanghatana.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;

@Service
public class ImageService {

    private final String uploadDir = "images/";

    // Upload Image
    public String uploadImage(MultipartFile file) throws IOException {

        // 🔹 Create folder if not exists
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // 🔹 Generate unique filename using timeMillis
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        // 🔹 Save file
        File savedFile = new File(uploadDir + fileName);
        FileOutputStream fos = new FileOutputStream(savedFile);
        fos.write(file.getBytes());
        fos.close();

        return fileName;
    }

    // Get Image
    public byte[] getImage(String fileName) throws IOException {
        File file = new File(uploadDir + fileName);

        if (!file.exists()) {
            throw new RuntimeException("Image not found: " + fileName);
        }

        return Files.readAllBytes(file.toPath());
    }
}