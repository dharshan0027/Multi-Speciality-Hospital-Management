package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.MedicalRecord;

public interface MedicalRecordService {
    MedicalRecord save(MedicalRecord record);
    MedicalRecord findById(Long id);
    MedicalRecord update(Long id, MedicalRecord record);
    List<MedicalRecord> findByPatient(Long id);
}
