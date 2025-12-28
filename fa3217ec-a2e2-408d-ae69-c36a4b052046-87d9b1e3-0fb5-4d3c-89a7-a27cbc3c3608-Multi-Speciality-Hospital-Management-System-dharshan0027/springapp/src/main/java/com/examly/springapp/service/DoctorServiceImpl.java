package com.examly.springapp.service;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository repo;

    public Doctor save(Doctor d) { return repo.save(d); }

    public List<Doctor> findAll() { return repo.findAll(); }

    public Doctor findById(Long id) { return repo.findById(id).orElse(null); }

    public Doctor update(Long id, Doctor d) {
        d.setId(id);
        return repo.save(d);
    }

    public Page<Doctor> findPaged(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }
}
