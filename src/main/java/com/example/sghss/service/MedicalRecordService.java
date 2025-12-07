package com.example.sghss.service;

import com.example.sghss.model.MedicalRecord;
import com.example.sghss.repository.MedicalRecordRepository;
import com.example.sghss.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private PatientRepository patientRepository;

    public MedicalRecord create(MedicalRecord record) {
        if (record.getPatient() == null || record.getPatient().getId() == null) {
            throw new RuntimeException("Paciente é obrigatório");
        }

        if (!patientRepository.existsById(record.getPatient().getId())) {
            throw new RuntimeException("Paciente não encontrado com ID: " + record.getPatient().getId());
        }

        return medicalRecordRepository.save(record);
    }

    public List<MedicalRecord> listAll() {
        return medicalRecordRepository.findAll();
    }

    public Optional<MedicalRecord> findById(Long id) {
        return medicalRecordRepository.findById(id);
    }

    public List<MedicalRecord> findByPatientId(Long patientId) {
        return medicalRecordRepository.findByPatientId(patientId);
    }

    public MedicalRecord update(Long id, MedicalRecord recordDetails) {
        MedicalRecord record = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prontuário não encontrado"));

        record.setHistorico(recordDetails.getHistorico());

        if (recordDetails.getPatient() != null && recordDetails.getPatient().getId() != null) {
            if (!patientRepository.existsById(recordDetails.getPatient().getId())) {
                throw new RuntimeException("Paciente não encontrado com ID: " + recordDetails.getPatient().getId());
            }
            record.setPatient(recordDetails.getPatient());
        }

        return medicalRecordRepository.save(record);
    }

    public void delete(Long id) {
        if (!medicalRecordRepository.existsById(id)) {
            throw new RuntimeException("Prontuário não encontrado");
        }
        medicalRecordRepository.deleteById(id);
    }
}