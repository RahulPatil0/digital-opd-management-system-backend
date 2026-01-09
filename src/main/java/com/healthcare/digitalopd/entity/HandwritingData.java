package com.healthcare.digitalopd.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "handwriting_data")
public class HandwritingData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "snapshot_id", unique = true)
    private PrescriptionSnapshot snapshot;

    private Integer canvasWidth;
    private Integer canvasHeight;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String strokeData; // JSON strokes

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String previewImage; // Base64 or file path

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // getters & setters


    public Integer getCanvasHeight() {
        return canvasHeight;
    }

    public void setCanvasHeight(Integer canvasHeight) {
        this.canvasHeight = canvasHeight;
    }

    public Integer getCanvasWidth() {
        return canvasWidth;
    }

    public void setCanvasWidth(Integer canvasWidth) {
        this.canvasWidth = canvasWidth;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPreviewImage() {
        return previewImage;
    }

    public void setPreviewImage(String previewImage) {
        this.previewImage = previewImage;
    }

    public PrescriptionSnapshot getSnapshot() {
        return snapshot;
    }

    public void setSnapshot(PrescriptionSnapshot snapshot) {
        this.snapshot = snapshot;
    }

    public String getStrokeData() {
        return strokeData;
    }

    public void setStrokeData(String strokeData) {
        this.strokeData = strokeData;
    }
}
