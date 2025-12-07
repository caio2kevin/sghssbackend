
package com.example.sghss.controller;

import com.example.sghss.model.Patient;
import com.example.sghss.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PatientController {
    private final PatientService service;
    public PatientController(PatientService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<Patient> create(@Valid @RequestBody Patient p){
        var created = service.create(p);
        return ResponseEntity.created(URI.create("/api/pacientes/"+created.getId())).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Patient>> all(){ return ResponseEntity.ok(service.listAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> get(@PathVariable Long id){
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> update(@PathVariable Long id, @Valid @RequestBody Patient p){
        return ResponseEntity.ok(service.update(id, p));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
