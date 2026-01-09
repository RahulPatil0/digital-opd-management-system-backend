package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.PrescriptionSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PrescriptionSnapshotRepository extends JpaRepository<PrescriptionSnapshot, Long> {

    Optional<PrescriptionSnapshot> findByIdAndHospital_Id(Long id, Long hospitalId);

    Optional<PrescriptionSnapshot> findByPrescription_Id(Long prescriptionId);
}

