package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HospitalRepository extends JpaRepository<Hospital, Long> {
}
