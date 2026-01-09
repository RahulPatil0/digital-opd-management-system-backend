package com.healthcare.digitalopd.service.impl;

import com.healthcare.digitalopd.entity.Medicine;
import com.healthcare.digitalopd.entity.Prescription;
import com.healthcare.digitalopd.entity.User;
import com.healthcare.digitalopd.entity.enums.PrescriptionStatus;
import com.healthcare.digitalopd.repository.MedicineRepository;
import com.healthcare.digitalopd.repository.PrescriptionRepository;
import com.healthcare.digitalopd.service.PrescriptionService;
import com.healthcare.digitalopd.util.SecurityUtil;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final MedicineRepository medicineRepository;

    public PrescriptionServiceImpl(
            PrescriptionRepository prescriptionRepository,
            MedicineRepository medicineRepository
    ) {
        this.prescriptionRepository = prescriptionRepository;
        this.medicineRepository = medicineRepository;
    }

    @Override
    public Medicine addMedicine(Long prescriptionId, Medicine medicine) {

        User doctor = SecurityUtil.getCurrentUser();

        Prescription prescription = prescriptionRepository
                .findByIdAndHospital(prescriptionId, doctor.getHospital())
                .orElseThrow(() -> new RuntimeException("Prescription not found"));

        if (!doctor.getRole().name().equals("DOCTOR")) {
            throw new RuntimeException("Only doctors can edit prescriptions");
        }

        if (!prescription.getActive()
                || prescription.getStatus() != PrescriptionStatus.DRAFT) {
            throw new RuntimeException("Prescription cannot be edited");
        }

        medicine.setPrescription(prescription);
        return medicineRepository.save(medicine);
    }

    @Override
    public void removeMedicine(Long medicineId) {

        User doctor = SecurityUtil.getCurrentUser();

        Medicine medicine = medicineRepository
                .findById(medicineId)
                .orElseThrow(() -> new RuntimeException("Medicine not found"));

        Prescription prescription = medicine.getPrescription();

        if (!prescription.getHospital().equals(doctor.getHospital())) {
            throw new RuntimeException("Access denied");
        }

        if (!doctor.getRole().name().equals("DOCTOR")) {
            throw new RuntimeException("Only doctors can edit prescriptions");
        }

        if (prescription.getStatus() != PrescriptionStatus.DRAFT) {
            throw new RuntimeException("Prescription locked");
        }

        medicineRepository.delete(medicine);
    }
}
