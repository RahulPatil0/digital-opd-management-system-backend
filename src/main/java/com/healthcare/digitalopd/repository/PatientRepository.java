package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.Hospital;
import com.healthcare.digitalopd.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByIdAndHospital(Long id, Hospital hospital);

    List<Patient> findByMobileAndHospital(String mobile, Hospital hospital);

    List<Patient> findByMobile(String mobile);
}
