package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.Visit;
import com.healthcare.digitalopd.entity.enums.VisitStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VisitRepository extends JpaRepository<Visit, Long> {

    Optional<Visit> findByIdAndHospital_Id(Long id, Long hospitalId);

    List<Visit> findByPatient_IdAndHospital_Id(Long patientId, Long hospitalId);

    List<Visit> findByDoctor_IdAndHospital_Id(Long doctorId, Long hospitalId);

    long countByHospital_IdAndStatus(Long hospitalId, VisitStatus status);
}

