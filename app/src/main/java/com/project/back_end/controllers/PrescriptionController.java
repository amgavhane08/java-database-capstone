package com.project.back_end.controllers;

import com.project.back_end.models.Prescription;
import com.project.back_end.services.PrescriptionService;
import com.project.back_end.services.TokenService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;
    private final TokenService tokenService;

    public PrescriptionController(
            PrescriptionService prescriptionService,
            TokenService tokenService) {
        this.prescriptionService = prescriptionService;
        this.tokenService = tokenService;
    }

    @PostMapping
    public ResponseEntity<?> createPrescription(
            @RequestHeader("Authorization") String token,
            @Valid @RequestBody Prescription prescription) {

        try {
            if (token == null || !tokenService.validateToken(token)) {
                return ResponseEntity.status(401)
                        .body(Map.of("message", "Invalid or missing token"));
            }

            Prescription saved = prescriptionService.savePrescription(prescription);

            return ResponseEntity.ok(Map.of(
                    "message", "Prescription saved successfully",
                    "prescriptionId", saved.getPrescriptionId()
            ));

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Unable to save prescription"));
        }
    }
}
