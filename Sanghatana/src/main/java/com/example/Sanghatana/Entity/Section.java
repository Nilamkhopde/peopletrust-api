package com.example.Sanghatana.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Section {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String sectionName;

    private LocalDateTime createdOn;
    // 🔹 Relation with Content (One Section → Many Contents)
    @OneToMany(mappedBy = "section", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore   // 🔥 ADD THIS

    private List<Content> contents;


    // AUTO SET DATE
    @PrePersist
    public void onCreate() {
        this.createdOn = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSectionName() {
        return sectionName;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    public List<Content> getContents() {
        return contents;
    }

    public void setContents(List<Content> contents) {
        this.contents = contents;
    }

    public Section(Long id, String sectionName, LocalDateTime createdOn, List<Content> contents) {
        this.id = id;
        this.sectionName = sectionName;
        this.createdOn = createdOn;
        this.contents = contents;
    }

    public Section() {
    }
}