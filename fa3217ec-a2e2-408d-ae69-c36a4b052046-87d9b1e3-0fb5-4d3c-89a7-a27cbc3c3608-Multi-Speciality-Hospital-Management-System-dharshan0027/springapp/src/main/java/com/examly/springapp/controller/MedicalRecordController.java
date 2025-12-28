package com.examly.springapp.controller;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/medicalrecords")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService service;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody MedicalRecord m) {
        return new ResponseEntity<>(service.save(m), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody MedicalRecord m) {
        return ResponseEntity.ok(service.update(id, m));
    }

    @GetMapping("/patient/{pid}")
    public ResponseEntity<?> getByPatient(@PathVariable Long pid) {
        List<MedicalRecord> list = service.findByPatient(pid);
        if (list.isEmpty())
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No medical records found");
        return ResponseEntity.ok(list);
    }
}
