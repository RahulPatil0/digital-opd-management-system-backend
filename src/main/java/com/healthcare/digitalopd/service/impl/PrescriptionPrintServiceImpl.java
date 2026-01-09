package com.healthcare.digitalopd.service.impl;

import com.healthcare.digitalopd.entity.*;
import com.healthcare.digitalopd.entity.enums.PrescriptionStatus;
import com.healthcare.digitalopd.entity.enums.VisitStatus;
import com.healthcare.digitalopd.repository.*;
import com.healthcare.digitalopd.service.NotificationService;
import com.healthcare.digitalopd.service.PrescriptionPrintService;
import com.healthcare.digitalopd.util.SecurityUtil;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class PrescriptionPrintServiceImpl implements PrescriptionPrintService {

    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionSnapshotRepository snapshotRepository;
    private final DoctorSnapshotRepository doctorSnapshotRepository;
    private final HandwritingDataRepository handwritingDataRepository;
    private final VisitRepository visitRepository;
    private final AuditLogRepository auditLogRepository;
    private final NotificationService notificationService;

    public PrescriptionPrintServiceImpl(
            PrescriptionRepository prescriptionRepository,
            PrescriptionSnapshotRepository snapshotRepository,
            DoctorSnapshotRepository doctorSnapshotRepository,
            HandwritingDataRepository handwritingDataRepository,
            VisitRepository visitRepository,
            AuditLogRepository auditLogRepository,
            NotificationService notificationService
    ) {
        this.prescriptionRepository = prescriptionRepository;
        this.snapshotRepository = snapshotRepository;
        this.doctorSnapshotRepository = doctorSnapshotRepository;
        this.handwritingDataRepository = handwritingDataRepository;
        this.visitRepository = visitRepository;
        this.auditLogRepository = auditLogRepository;
        this.notificationService = notificationService;
    }

    @Override
    public void printPrescription(
            Long prescriptionId,
            String strokeData,
            String previewImage,
            Integer canvasWidth,
            Integer canvasHeight
    ) {

        User doctor = SecurityUtil.getCurrentUser();

        Prescription prescription = prescriptionRepository
                .findByIdAndHospital(prescriptionId, doctor.getHospital())
                .orElseThrow(() -> new RuntimeException("Prescription not found"));

        if (!doctor.getRole().name().equals("DOCTOR")) {
            throw new RuntimeException("Only doctors can print prescriptions");
        }

        if (prescription.getStatus() != PrescriptionStatus.DRAFT) {
            throw new RuntimeException("Prescription already printed");
        }

        Visit visit = prescription.getVisit();

        if (visit.getStatus() != VisitStatus.OPEN) {
            throw new RuntimeException("Visit already closed");
        }

        PrescriptionSnapshot snapshot = new PrescriptionSnapshot();
        snapshot.setPrescription(prescription);
        snapshot.setHospital(prescription.getHospital());
        snapshotRepository.save(snapshot);

        DoctorProfile profile = doctor.getDoctorProfile();

        DoctorSnapshot doctorSnapshot = new DoctorSnapshot();
        doctorSnapshot.setSnapshot(snapshot);
        doctorSnapshot.setDoctorName(doctor.getName());
        doctorSnapshot.setQualification(profile.getQualification());
        doctorSnapshot.setRegistrationNumber(profile.getRegistrationNumber());
        doctorSnapshot.setHospitalName(profile.getHospitalName());
        doctorSnapshotRepository.save(doctorSnapshot);

        HandwritingData handwriting = new HandwritingData();
        handwriting.setSnapshot(snapshot);
        handwriting.setStrokeData(strokeData);
        handwriting.setPreviewImage(previewImage);
        handwriting.setCanvasWidth(canvasWidth);
        handwriting.setCanvasHeight(canvasHeight);
        handwritingDataRepository.save(handwriting);

        prescription.setStatus(PrescriptionStatus.FINAL);
        prescription.setActive(false);
        prescriptionRepository.save(prescription);

        visit.setStatus(VisitStatus.CLOSED);
        visitRepository.save(visit);

        AuditLog audit = new AuditLog();
        audit.setEntity("PRESCRIPTION");
        audit.setEntityId(prescription.getId());
        audit.setAction("PRINTED");
        audit.setPerformedBy(doctor);
        audit.setHospital(doctor.getHospital());
        auditLogRepository.save(audit);

        notificationService.sendPrescription(snapshot);
    }
}
