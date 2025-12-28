package com.examly.springapp.service;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {

    @Autowired
    private MedicalRecordRepository repo;

    public MedicalRecord save(MedicalRecord m) { return repo.save(m); }

    public MedicalRecord update(Long id, MedicalRecord m) {
        m.setId(id);
        return repo.save(m);
    }

    public MedicalRecord findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<MedicalRecord> findByPatient(Long pid) {
        return repo.findByPatientId(pid);
    }
}
