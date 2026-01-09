package com.healthcare.digitalopd.service.impl;

import com.healthcare.digitalopd.entity.Hospital;
import com.healthcare.digitalopd.entity.NotificationLog;
import com.healthcare.digitalopd.entity.Patient;
import com.healthcare.digitalopd.entity.PrescriptionSnapshot;
import com.healthcare.digitalopd.repository.NotificationLogRepository;
import com.healthcare.digitalopd.service.NotificationService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationLogRepository notificationLogRepository;

    public NotificationServiceImpl(NotificationLogRepository notificationLogRepository) {
        this.notificationLogRepository = notificationLogRepository;
    }

    @Override
    public void sendPrescription(PrescriptionSnapshot snapshot) {

        Patient patient = snapshot
                .getPrescription()
                .getVisit()
                .getPatient();

        Hospital hospital = snapshot.getHospital();

        NotificationLog log = new NotificationLog();
        log.setPatient(patient);
        log.setPrescription(snapshot.getPrescription());
        log.setHospital(hospital);
        log.setChannel("WHATSAPP");

        try {
            // External WhatsApp API call will be integrated here
            // sendImage(patient.getMobile(), snapshot.getHandwritingPreview());

            log.setStatus("SENT");
            log.setMessage("Prescription image sent via WhatsApp");

        } catch (Exception ex) {

            log.setStatus("FAILED");
            log.setMessage("WhatsApp send failed: " + ex.getMessage());
        }

        notificationLogRepository.save(log);
    }
}
