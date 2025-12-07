
package com.example.sghss.controller;

import com.example.sghss.model.Appointment;
import com.example.sghss.service.AppointmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/consultas")
public class AppointmentController {
    private final AppointmentService service;
    public AppointmentController(AppointmentService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<Appointment> create(@RequestBody Appointment a){
        var created = service.create(a);
        return ResponseEntity.created(URI.create("/api/consultas/"+created.getId())).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Appointment>> all(){ return ResponseEntity.ok(service.listAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> get(@PathVariable Long id){
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Appointment> updateStatus(@PathVariable Long id, @RequestParam String status){
        var updated = service.updateStatus(id, status);
        if(updated==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }
}
