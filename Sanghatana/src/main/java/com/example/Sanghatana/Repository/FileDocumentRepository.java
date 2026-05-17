package com.example.Sanghatana.Repository;

import com.example.Sanghatana.Entity.FileDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileDocumentRepository
        extends JpaRepository<FileDocument, Long> {
}