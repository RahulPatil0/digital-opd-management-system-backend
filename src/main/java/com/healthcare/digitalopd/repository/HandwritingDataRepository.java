package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.HandwritingData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HandwritingDataRepository
        extends JpaRepository<HandwritingData, Long> {
}
