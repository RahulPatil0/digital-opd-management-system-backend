package com.healthcare.digitalopd.entity;

import jakarta.persistence.*;

@Entity
@Table(
        name = "doctor_snapshots",
        indexes = {
                @Index(name = "idx_doctor_snapshot_snapshot", columnList = "snapshot_id", unique = true)
        }

)
public class DoctorSnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "snapshot_id", unique = true)
    private PrescriptionSnapshot snapshot;

    @ManyToOne(optional = false)
    @JoinColumn(name = "hospital_id")
    private Hospital hospital;


    @Column(nullable = false, length = 150)
    private String doctorName;

    @Column(nullable = false, length = 150)
    private String qualification;

    @Column(nullable = false, length = 100)
    private String registrationNumber;

    @Column(length = 150)
    private String hospitalName;

    /* ======================
       GETTERS & SETTERS
       ====================== */

    public Long getId() {
        return id;
    }

    public PrescriptionSnapshot getSnapshot() {
        return snapshot;
    }

    public void setSnapshot(PrescriptionSnapshot snapshot) {
        this.snapshot = snapshot;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }
}
