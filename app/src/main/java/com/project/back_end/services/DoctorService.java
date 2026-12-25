package com.project.back_end.services;

import com.project.back_end.models.Doctor;
import com.project.back_end.repositories.DoctorRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<String> getAvailableSlots(Integer doctorId, LocalDate date) {
        Optional<Doctor> doctor = doctorRepository.findById(doctorId);

        if (doctor.isEmpty() || date == null) {
            return List.of();
        }

        return doctor.get().getAvailableTimes() == null
                ? List.of()
                : doctor.get().getAvailableTimes();
    }

    public ResponseEntity<?> validateDoctorLogin(String email, String password) {
        Optional<Doctor> doctor = doctorRepository.findByEmail(email);

        if (doctor.isPresent()
                && doctor.get().getPassword().equals(password)) {
            return ResponseEntity.ok(Map.of(
                    "message", "Doctor login successful",
                    "doctorId", doctor.get().getDoctorId()
            ));
        }

        return ResponseEntity.status(401)
                .body(Map.of("message", "Invalid email or password"));
    }
}
