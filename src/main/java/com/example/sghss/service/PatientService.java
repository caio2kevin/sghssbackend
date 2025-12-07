
package com.example.sghss.service;

import com.example.sghss.model.Patient;
import com.example.sghss.repository.PatientRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    private final PatientRepository repo;
    public PatientService(PatientRepository repo) { this.repo = repo; }

    public Patient create(Patient p) { return repo.save(p); }
    public Optional<Patient> findById(Long id){ return repo.findById(id); }
    public List<Patient> listAll(){ return repo.findAll(); }
    public Patient update(Long id, Patient p){
        p.setId(id);
        return repo.save(p);
    }
    public void delete(Long id){ repo.deleteById(id); }
}
