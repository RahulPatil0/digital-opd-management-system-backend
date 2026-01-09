package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.NotificationLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationLogRepository extends JpaRepository<NotificationLog, Long> {

    List<NotificationLog> findByPatient_Id(Long patientId);
}

