package com.hospital.hms.controller;

import com.hospital.hms.entity.Appointment;
import com.hospital.hms.service.AppointmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;
    public AppointmentController(AppointmentService service) { this.service = service; }

    @GetMapping                         public List<Appointment>          getAll()                              { return service.getAll(); }
    @GetMapping("/{id}")                public ResponseEntity<Appointment> getById(@PathVariable Long id)        { return ResponseEntity.ok(service.getById(id)); }
    @PostMapping                        public ResponseEntity<Appointment> book(@RequestBody Appointment a)      { return ResponseEntity.ok(service.book(a)); }
    @PatchMapping("/{id}/complete")     public ResponseEntity<Appointment> complete(@PathVariable Long id)       { return ResponseEntity.ok(service.complete(id)); }
    @GetMapping("/patient/{patientId}") public List<Appointment>          byPatient(@PathVariable Long patientId){ return service.getByPatient(patientId); }
}