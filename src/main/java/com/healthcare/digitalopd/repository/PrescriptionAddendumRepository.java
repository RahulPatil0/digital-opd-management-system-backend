package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.PrescriptionAddendum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrescriptionAddendumRepository extends JpaRepository<PrescriptionAddendum, Long> {

    List<PrescriptionAddendum> findByPrescription_Id(Long prescriptionId);

    Optional<PrescriptionAddendum> findByIdAndHospital_Id(Long id, Long hospitalId);
}

