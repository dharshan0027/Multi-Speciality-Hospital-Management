package com.examly.springapp.service;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository repo;

    public Appointment save(Appointment a) { return repo.save(a); }

    public Appointment update(Long id, Appointment a) {
        a.setId(id);
        return repo.save(a);
    }

    public Appointment findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Appointment> findByStatus(String status) {
        return repo.findByStatus(status);
    }
}
