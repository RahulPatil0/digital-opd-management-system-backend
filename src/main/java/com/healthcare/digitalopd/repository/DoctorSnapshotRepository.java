package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.DoctorSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorSnapshotRepository
        extends JpaRepository<DoctorSnapshot, Long> {
}
