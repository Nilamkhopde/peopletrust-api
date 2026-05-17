package com.example.Sanghatana.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Content {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long contentId;

    private String contentName;
    private String contentType;
    private String contentPersonName;
    private String contentRole;

    @Column(length = 2000)
    private String contentDescription;

    private String contentImage; // store image file name

    private LocalDateTime createdOn;

    // 🔹 Relation with Section
    @ManyToOne
    @JoinColumn(name = "section_id", nullable = false)

    private Section section;

    // AUTO DATE
    @PrePersist
    public void onCreate() {
        this.createdOn = LocalDateTime.now();
    }

    // Getters & Setters
    public Long getContentId() { return contentId; }
    public void setContentId(Long contentId) { this.contentId = contentId; }

    public String getContentName() { return contentName; }
    public void setContentName(String contentName) { this.contentName = contentName; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public String getContentPersonName() { return contentPersonName; }
    public void setContentPersonName(String contentPersonName) { this.contentPersonName = contentPersonName; }

    public String getContentRole() { return contentRole; }
    public void setContentRole(String contentRole) { this.contentRole = contentRole; }

    public String getContentDescription() { return contentDescription; }
    public void setContentDescription(String contentDescription) { this.contentDescription = contentDescription; }

    public String getContentImage() { return contentImage; }
    public void setContentImage(String contentImage) { this.contentImage = contentImage; }

    public LocalDateTime getCreatedOn() { return createdOn; }
    public void setCreatedOn(LocalDateTime createdOn) { this.createdOn = createdOn; }

    public Section getSection() { return section; }
    public void setSection(Section section) { this.section = section; }
}