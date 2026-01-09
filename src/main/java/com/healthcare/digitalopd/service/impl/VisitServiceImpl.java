package com.healthcare.digitalopd.service.impl;

import com.healthcare.digitalopd.entity.*;
import com.healthcare.digitalopd.entity.enums.PrescriptionStatus;
import com.healthcare.digitalopd.entity.enums.VisitStatus;
import com.healthcare.digitalopd.repository.*;
import com.healthcare.digitalopd.service.VisitService;
import com.healthcare.digitalopd.util.SecurityUtil;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class VisitServiceImpl implements VisitService {

    private final VisitRepository visitRepository;
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final PrescriptionRepository prescriptionRepository;

    public VisitServiceImpl(
            VisitRepository visitRepository,
            PatientRepository patientRepository,
            UserRepository userRepository,
            PrescriptionRepository prescriptionRepository
    ) {
        this.visitRepository = visitRepository;
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
        this.prescriptionRepository = prescriptionRepository;
    }

    @Override
    public Visit createVisit(Long patientId, Long doctorId) {

        User loggedInUser = SecurityUtil.getCurrentUser();
        Hospital hospital = loggedInUser.getHospital();

        Patient patient = patientRepository
                .findByIdAndHospital(patientId, hospital)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        User doctor = userRepository
                .findByIdAndHospital(doctorId, hospital)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        // 1️⃣ Create Visit
        Visit visit = new Visit();
        visit.setPatient(patient);
        visit.setDoctor(doctor);
        visit.setHospital(hospital);
        visit.setStatus(VisitStatus.OPEN);

        Visit savedVisit = visitRepository.save(visit);

        // 2️⃣ Create empty Prescription
        Prescription prescription = new Prescription();
        prescription.setVisit(savedVisit);
        prescription.setHospital(hospital);
        prescription.setStatus(PrescriptionStatus.DRAFT);
        prescription.setVersion(1);
        prescription.setActive(true);

        prescriptionRepository.save(prescription);

        return savedVisit;
    }
}
