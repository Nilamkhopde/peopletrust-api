package com.example.Sanghatana.Controller;

import com.example.Sanghatana.Entity.Content;
import com.example.Sanghatana.Entity.Section;
import com.example.Sanghatana.Repository.ContentRepository;
import com.example.Sanghatana.Service.SectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/api/sections")
    @CrossOrigin("*")
    public class SectionController {

        @Autowired
        private SectionService service;
        @Autowired
        private ContentRepository contentRepository;


        @PostMapping
        public Section add(@RequestBody Section s) {
            return service.addSection(s);
        }

        @GetMapping
        public List<Section> getAll() {
            return service.getAll();
        }

        @DeleteMapping("/{id}")
        public void delete(@PathVariable Long id) {
            service.delete(id);
        }

        @PutMapping("/{id}")
        public Section update(@PathVariable Long id, @RequestBody Section s) {
            return service.update(id, s);
        }

        @GetMapping("/section/{id}")
        public List<Content> getContentBySection(
                @PathVariable Long id
        ) {
            return contentRepository.findBySectionId(id);
        }
    }

