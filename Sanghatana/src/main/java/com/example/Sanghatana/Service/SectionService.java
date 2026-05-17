package com.example.Sanghatana.Service;

import com.example.Sanghatana.Entity.Section;
import com.example.Sanghatana.Repository.SectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SectionService {

    @Autowired
    private SectionRepository repo;

    public Section addSection(Section s) {
        return repo.save(s);
    }

    public List<Section> getAll() {
        return repo.findAll();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Section update(Long id, Section newData) {
        Section s = repo.findById(id).orElseThrow();

        s.setSectionName(newData.getSectionName());
        return repo.save(s);
    }
}