
package com.example.sghss.service;

import com.example.sghss.model.Appointment;
import com.example.sghss.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {
    private final AppointmentRepository repo;
    public AppointmentService(AppointmentRepository repo){ this.repo = repo; }

    public Appointment create(Appointment a){ a.setStatus("SCHEDULED"); return repo.save(a); }
    public Optional<Appointment> findById(Long id){ return repo.findById(id); }
    public List<Appointment> listAll(){ return repo.findAll(); }
    public List<Appointment> findByPatient(Long patientId){ return repo.findByPatientId(patientId); }
    public Appointment updateStatus(Long id, String status){
        var opt = repo.findById(id);
        if(opt.isEmpty()) return null;
        var ap = opt.get();
        ap.setStatus(status);
        return repo.save(ap);
    }
}
