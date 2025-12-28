package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.*;

import com.examly.springapp.model.Doctor;

public interface DoctorService {
    Doctor save(Doctor doctor);
    List<Doctor> findAll();
    Doctor findById(Long id);
    Doctor update(Long id, Doctor doctor);
    Page<Doctor> findPaged(int page, int size);
}
