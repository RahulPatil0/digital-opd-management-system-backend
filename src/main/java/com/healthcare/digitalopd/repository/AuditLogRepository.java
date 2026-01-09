package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByHospital_IdOrderByPerformedAtDesc(Long hospitalId);
}

