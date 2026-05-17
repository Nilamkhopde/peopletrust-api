package com.example.Sanghatana.Repository;

import com.example.Sanghatana.Entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContentRepository extends JpaRepository<Content, Long> {
    List<Content> findBySectionId(Long sectionId);
}