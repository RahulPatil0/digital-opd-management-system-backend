package com.healthcare.digitalopd.service;

import com.healthcare.digitalopd.entity.Medicine;

public interface PrescriptionService {

    Medicine addMedicine(
            Long prescriptionId,
            Medicine medicine
    );

    void removeMedicine(Long medicineId);
}
