package com.healthcare.digitalopd.controller;

import com.healthcare.digitalopd.entity.Hospital;
import com.healthcare.digitalopd.entity.Patient;
import com.healthcare.digitalopd.repository.PatientRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    private final PatientRepository patientRepository;

    public PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    /* ===============================
       1️⃣ REGISTER PATIENT
       =============================== */
    @PostMapping
    public ResponseEntity<Patient> registerPatient(@RequestBody Patient patient) {

        // TEMPORARY: assign default hospital for testing
        Hospital hospital = new Hospital();
        hospital.setId(1L); // <-- use the hospital ID from DB

        patient.setHospital(hospital);

        Patient saved = patientRepository.save(patient);
        return ResponseEntity.ok(saved);
    }
}