package com.healthcare.digitalopd.service;

import com.healthcare.digitalopd.entity.PrescriptionSnapshot;

public interface NotificationService {

    void sendPrescription(PrescriptionSnapshot snapshot);

}
