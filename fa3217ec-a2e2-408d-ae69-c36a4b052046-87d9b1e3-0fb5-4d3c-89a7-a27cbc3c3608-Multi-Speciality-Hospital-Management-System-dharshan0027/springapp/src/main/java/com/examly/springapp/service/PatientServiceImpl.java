package com.examly.springapp.service;

import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository repo;

    public Patient save(Patient p) { return repo.save(p); }

    public Patient findById(Long id) { return repo.findById(id).orElse(null); }

    public Patient update(Long id, Patient p) {
        p.setId(id);
        return repo.save(p);
    }
}
