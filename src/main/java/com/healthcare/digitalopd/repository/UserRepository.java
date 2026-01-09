package com.healthcare.digitalopd.repository;

import com.healthcare.digitalopd.entity.Hospital;
import com.healthcare.digitalopd.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByIdAndHospital(Long id, Hospital hospital);

    Optional<User> findByUsernameAndHospital(
            String username,
            Hospital hospital
    );
}
