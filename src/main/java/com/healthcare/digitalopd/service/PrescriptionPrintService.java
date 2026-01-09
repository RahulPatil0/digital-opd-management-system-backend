package com.healthcare.digitalopd.service;

public interface PrescriptionPrintService {

    void printPrescription(
            Long prescriptionId,
            String strokeData,
            String previewImage,
            Integer canvasWidth,
            Integer canvasHeight
    );
}
