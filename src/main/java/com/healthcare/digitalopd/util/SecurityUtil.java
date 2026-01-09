package com.healthcare.digitalopd.util;

import com.healthcare.digitalopd.entity.Hospital;
import com.healthcare.digitalopd.entity.User;
import com.healthcare.digitalopd.repository.HospitalRepository;
import com.healthcare.digitalopd.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtil {

    private static UserRepository userRepository;
    private static HospitalRepository hospitalRepository;

    public SecurityUtil(
            UserRepository userRepository,
            HospitalRepository hospitalRepository
    ) {
        SecurityUtil.userRepository = userRepository;
        SecurityUtil.hospitalRepository = hospitalRepository;
    }

    // TEMP DEV MODE (will be replaced by JWT)
    public static User getCurrentUser() {

        User doctor = userRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Dev doctor not found"));

        Hospital hospital = hospitalRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Dev hospital not found"));

        doctor.setHospital(hospital);
        return doctor;
    }
}
