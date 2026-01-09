package com.healthcare.digitalopd.entity;

import jakarta.persistence.*;

@Entity
@Table(
        name = "diagnoses",
        indexes = {
                @Index(name = "idx_diagnosis_visit", columnList = "visit_id")
        }
)
public class Diagnosis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "visit_id")
    private Visit visit;

    @Column(nullable = false, length = 500)
    private String diagnosis;

    /* ======================
       GETTERS & SETTERS
       ====================== */

    public Long getId() {
        return id;
    }

    public Visit getVisit() {
        return visit;
    }

    public void setVisit(Visit visit) {
        this.visit = visit;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
}
