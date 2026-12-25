package com.project.back_end.services;

import com.project.back_end.models.Prescription;
import com.project.back_end.repositories.PrescriptionRepository;

import org.springframework.stereotype.Service;

@Service
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    public PrescriptionService(PrescriptionRepository prescriptionRepository) {
        this.prescriptionRepository = prescriptionRepository;
    }

    public Prescription savePrescription(Prescription prescription) {
        if (prescription == null || prescription.getMedication() == null
                || prescription.getMedication().isBlank()) {
            throw new IllegalArgumentException("Medication is required");
        }

        return prescriptionRepository.save(prescription);
    }
}
