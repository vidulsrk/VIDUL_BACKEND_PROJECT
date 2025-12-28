package com.examly.springapp.service;

import com.examly.springapp.model.MedicalRecord;
import java.util.List;
import java.util.Optional;

public interface MedicalRecordService {
    MedicalRecord saveMedicalRecord(MedicalRecord medicalRecord);
    List<MedicalRecord> getAllMedicalRecords();
    Optional<MedicalRecord> getMedicalRecordById(Long id);
    MedicalRecord updateMedicalRecord(Long id, MedicalRecord medicalRecord);
    void deleteMedicalRecord(Long id);
    List<MedicalRecord> getMedicalRecordsByPatientId(Long patientId);
}