package com.project.back_end.controllers;

import com.project.back_end.models.Doctor;
import com.project.back_end.services.DoctorService;
import com.project.back_end.services.TokenService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;
    private final TokenService tokenService;

    public DoctorController(DoctorService doctorService, TokenService tokenService) {
        this.doctorService = doctorService;
        this.tokenService = tokenService;
    }

    @GetMapping("/availability")
    public ResponseEntity<?> getAvailability(
            @RequestHeader("Authorization") String token,
            @RequestParam Integer doctorId,
            @RequestParam String date) {

        try {
            if (token == null || !tokenService.validateToken(token)) {
                return ResponseEntity.status(401)
                        .body(Map.of("message", "Invalid or missing token"));
            }

            LocalDate selectedDate = LocalDate.parse(date);
            List<String> availableSlots =
                    doctorService.getAvailableSlots(doctorId, selectedDate);

            return ResponseEntity.ok(Map.of(
                    "doctorId", doctorId,
                    "date", selectedDate.toString(),
                    "availableSlots", availableSlots
            ));

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Unable to retrieve availability"));
        }
    }
}
