package com.example.Sanghatana.Service;

import com.example.Sanghatana.Entity.Content;
import com.example.Sanghatana.Entity.Section;
import com.example.Sanghatana.Repository.ContentRepository;
import com.example.Sanghatana.Repository.SectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ContentService {

    @Autowired
    private ContentRepository contentRepo;

    @Autowired
    private SectionRepository sectionRepo;

    @Autowired
    private ImageService imageService;

    public Content addContent(
            String contentName,
            String contentType,
            String personName,
            String role,
            String description,
            Long sectionId,
            MultipartFile image
    ) throws Exception {

        Section section = sectionRepo.findById(sectionId)
                .orElseThrow(() -> new RuntimeException("Section not found"));

        String fileName = imageService.uploadImage(image);

        Content content = new Content();
        content.setContentName(contentName);
        content.setContentType(contentType);
        content.setContentPersonName(personName);
        content.setContentRole(role);
        content.setContentDescription(description);
        content.setContentImage(fileName);
        content.setSection(section);

        return contentRepo.save(content);
    }


    public Content updateContent(
            Long id,
            String contentName,
            String contentType,
            String personName,
            String role,
            String description,
            Long sectionId,
            MultipartFile image
    ) throws Exception {

        Content content = contentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Content not found"));

        Section section = sectionRepo.findById(sectionId)
                .orElseThrow(() -> new RuntimeException("Section not found"));

        // 🔹 Update fields
        content.setContentName(contentName);
        content.setContentType(contentType);
        content.setContentPersonName(personName);
        content.setContentRole(role);
        content.setContentDescription(description);
        content.setSection(section);

        // 🔹 If new image uploaded
        if (image != null && !image.isEmpty()) {
            String fileName = imageService.uploadImage(image);
            content.setContentImage(fileName);
        }

        return contentRepo.save(content);
    }

    public void deleteContent(Long id) {
        Content content = contentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Content not found"));

        contentRepo.delete(content);
    }
    public
    List<Content> getAllContent() {
        return contentRepo.findAll();
    }

    public List<Content> getContentBySection(Long sectionId) {
        return contentRepo.findBySectionId(sectionId);
    }
}