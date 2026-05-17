package com.example.Sanghatana.Controller;

import com.example.Sanghatana.Entity.Content;
import com.example.Sanghatana.Service.ContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/content")
@CrossOrigin("*")
public class ContentController {

    @Autowired
    private ContentService service;

    @PostMapping
    public Content addContent(
            @RequestParam String contentName,
            @RequestParam String contentType,
            @RequestParam String personName,
            @RequestParam String role,
            @RequestParam String description,
            @RequestParam Long sectionId,
            @RequestParam MultipartFile image
    ) throws Exception {

        return service.addContent(
                contentName,
                contentType,
                personName,
                role,
                description,
                sectionId,
                image
        );
    }
    @PutMapping("/{id}")
    public Content updateContent(
            @PathVariable Long id,
            @RequestParam String contentName,
            @RequestParam String contentType,
            @RequestParam String personName,
            @RequestParam String role,
            @RequestParam String description,
            @RequestParam Long sectionId,
            @RequestParam(required = false) MultipartFile image
    ) throws Exception {

        return service.updateContent(
                id,
                contentName,
                contentType,
                personName,
                role,
                description,
                sectionId,
                image
        );
    }
    @DeleteMapping("/{id}")
    public String deleteContent(@PathVariable Long id) {
        service.deleteContent(id);
        return "Content Deleted Successfully";
    }
    @GetMapping
    public List<Content> getAllContent() {
        return service.getAllContent();
    }
    @GetMapping("/section/{id}")
    public List<Content> getContentBySection(@PathVariable Long id) {
        return service.getContentBySection(id);
    }
}