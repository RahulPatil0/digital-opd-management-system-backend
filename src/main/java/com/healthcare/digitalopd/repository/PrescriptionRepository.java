package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.Hospital;
import com.healthcare.digitalopd.entity.Patient;
import com.healthcare.digitalopd.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    Optional<Prescription> findByIdAndHospital(Long id, Hospital hospital);

    Optional<Prescription> findByVisit_IdAndActiveTrue(Long visitId);

    List<Prescription> findByHospital(Hospital hospital);

}
