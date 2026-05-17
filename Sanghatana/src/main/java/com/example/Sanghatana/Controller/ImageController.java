package com.example.Sanghatana.Controller;

import com.example.Sanghatana.Service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ImageController {

    @Autowired
    private ImageService imageService;

    // 🔹 Upload API
    @PostMapping("/upload")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            String fileName = imageService.uploadImage(file);
            return ResponseEntity.ok("Uploaded Successfully: " + fileName);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Upload Failed");
        }
    }

    // 🔹 Get Image API
    @GetMapping("/image/{fileName}")
    public ResponseEntity<byte[]> getImage(@PathVariable String fileName) {
        try {
            byte[] image = imageService.getImage(fileName);

            return ResponseEntity
                    .ok()
                    .contentType(MediaType.IMAGE_JPEG) // change if needed
                    .body(image);

        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}