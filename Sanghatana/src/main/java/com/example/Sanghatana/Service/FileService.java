package com.example.Sanghatana.Service;

import com.example.Sanghatana.Entity.FileDocument;
import com.example.Sanghatana.Repository.FileDocumentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
public class FileService {

    @Autowired
    private FileDocumentRepository repository;

    private final String UPLOAD_DIR = "uploads/";

    // =========================
    // UPLOAD FILE
    // =========================
    public FileDocument uploadFile(
            MultipartFile file
    ) throws Exception {

        Files.createDirectories(
                Paths.get(UPLOAD_DIR)
        );

        String fileName =
                UUID.randomUUID()
                        + "_"
                        + file.getOriginalFilename();

        Path filePath =
                Paths.get(UPLOAD_DIR, fileName);

        Files.copy(
                file.getInputStream(),
                filePath,
                StandardCopyOption.REPLACE_EXISTING
        );

        FileDocument doc = new FileDocument();

        doc.setFileName(fileName);
        doc.setFileType(file.getContentType());
        doc.setFilePath(filePath.toString());

        return repository.save(doc);
    }

    // =========================
    // DOWNLOAD FILE
    // =========================
    public Resource downloadFile(
            Long id
    ) throws Exception {

        FileDocument doc =
                repository.findById(id)
                        .orElseThrow();

        Path path =
                Paths.get(doc.getFilePath());

        return new UrlResource(path.toUri());
    }

    // =========================
    // GET ALL FILES
    // =========================
    public List<FileDocument> getAllFiles() {
        return repository.findAll();
    }

    // =========================
    // DELETE FILE
    // =========================
    public void deleteFile(Long id)
            throws Exception {

        FileDocument doc =
                repository.findById(id)
                        .orElseThrow();

        Files.deleteIfExists(
                Paths.get(doc.getFilePath())
        );

        repository.deleteById(id);
    }
}