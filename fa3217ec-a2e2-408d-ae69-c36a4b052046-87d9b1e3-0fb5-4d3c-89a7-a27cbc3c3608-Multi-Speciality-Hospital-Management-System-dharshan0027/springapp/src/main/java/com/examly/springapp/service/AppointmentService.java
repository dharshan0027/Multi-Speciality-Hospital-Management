package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Appointment;

public interface AppointmentService {
    Appointment save(Appointment appointment);
    Appointment findById(Long id);
    Appointment update(Long id, Appointment appointment);
    List<Appointment> findByStatus(String status);
}
