package com.project.back_end.services;

import com.project.back_end.models.Appointment;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentService {

    private final List<Appointment> appointments = new ArrayList<>();

    public List<Appointment> getAllAppointments() {
        return appointments;
    }

    public Appointment addAppointment(Appointment appointment) {
        appointments.add(appointment);
        return appointment;
    }

    public List<Appointment> getAppointmentsByPatientId(int patientId) {
        List<Appointment> result = new ArrayList<>();

        for (Appointment appointment : appointments) {
            if (appointment.getPatientId() == patientId) {
                result.add(appointment);
            }
        }

        return result;
    }

    public List<Appointment> getAppointmentsByDoctorId(int doctorId) {
        List<Appointment> result = new ArrayList<>();

        for (Appointment appointment : appointments) {
            if (appointment.getDoctorId() == doctorId) {
                result.add(appointment);
            }
        }

        return result;
    }
}
