package com.example.sghss.service;

import com.example.sghss.model.Doctor;
import com.example.sghss.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public Doctor createDoctor(Doctor doctor) {
        if (doctorRepository.existsByCrm(doctor.getCrm())) {
            throw new RuntimeException("CRM já cadastrado: " + doctor.getCrm());
        }
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    public Optional<Doctor> getDoctorByCrm(String crm) {
        return doctorRepository.findByCrm(crm);
    }

    public Doctor updateDoctor(Long id, Doctor doctorDetails) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médico não encontrado"));

        doctor.setNome(doctorDetails.getNome());
        doctor.setCrm(doctorDetails.getCrm());
        doctor.setEspecialidade(doctorDetails.getEspecialidade());
        doctor.setEmail(doctorDetails.getEmail());

        return doctorRepository.save(doctor);
    }

    public void deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new RuntimeException("Médico não encontrado");
        }
        doctorRepository.deleteById(id);
    }
}