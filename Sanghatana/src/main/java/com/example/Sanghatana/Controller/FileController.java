package com.example.Sanghatana.Controller;

import com.example.Sanghatana.Entity.FileDocument;
import com.example.Sanghatana.Service.FileService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/files")
@CrossOrigin("*")
public class FileController {

    @Autowired
    private FileService service;

    // =========================
    // UPLOAD
    // =========================
    @PostMapping("/upload")
    public FileDocument uploadFile(
            @RequestParam MultipartFile file
    ) throws Exception {

        return service.uploadFile(file);
    }

    // =========================
    // DOWNLOAD
    // =========================
    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable Long id
    ) throws Exception {

        Resource resource =
                service.downloadFile(id);

        return ResponseEntity.ok()
                .contentType(
                        MediaType.APPLICATION_OCTET_STREAM
                )
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\""
                                + resource.getFilename()
                                + "\""
                )
                .body(resource);
    }

    // =========================
    // GET ALL FILES
    // =========================
    @GetMapping
    public List<FileDocument> getAllFiles() {
        return service.getAllFiles();
    }

    // =========================
    // DELETE FILE
    // =========================
    @DeleteMapping("/{id}")
    public String deleteFile(
            @PathVariable Long id
    ) throws Exception {

        service.deleteFile(id);

        return "File Deleted Successfully";
    }
}