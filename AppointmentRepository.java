package com.project.back_end.repositories;

import com.project.back_end.models.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository
        extends JpaRepository<Appointment, Integer> {

    List<Appointment>
    findByDoctor_DoctorIdAndAppointmentTimeGreaterThanEqualAndAppointmentTimeLessThan(
            Integer doctorId,
            LocalDateTime start,
            LocalDateTime end
    );
}
