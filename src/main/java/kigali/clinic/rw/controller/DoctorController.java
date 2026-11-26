package kigali.clinic.rw.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kigali.clinic.rw.domain.Doctor;
import kigali.clinic.rw.service.DoctorService;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping(value = "/api/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorServ;

    // ✅ SAVE → 201 Created on success
    @PostMapping(value = "/save")
    public ResponseEntity<?> saveDoctor(@RequestBody Doctor doctor) {

        String returnedMessage = doctorServ.saveDoctor(doctor);

        if (returnedMessage.equals("Doctor saved successfully")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);          // 201
        } else {
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);         // 409
        }
    }

    @GetMapping(value = "/all")
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return new ResponseEntity<>(doctorServ.getAllDoctors(), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getDoctorById(@PathVariable UUID id) {

        Doctor doctor = doctorServ.getDoctorById(id);

        if (doctor == null) {
            return new ResponseEntity<>("Doctor not found", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(doctor, HttpStatus.OK);
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<?> updateDoctor(@PathVariable UUID id, @RequestBody Doctor doctor) {

        String returnedMessage = doctorServ.updateDoctor(id, doctor);

        if (returnedMessage.equals("Doctor updated successfully")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<?> deleteDoctor(@PathVariable UUID id) {

        String returnedMessage = doctorServ.deleteDoctor(id);

        if (returnedMessage.equals("Doctor deleted successfully")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    // ---- Many-to-Many: Doctor <-> Specialization ----

    // ✅ FIXED: annotation syntax was broken
    @PostMapping(value = "/{doctorId}/specialization/{specializationId}")
    public ResponseEntity<?> assignSpecialization(
            @PathVariable UUID doctorId,
            @PathVariable UUID specializationId) {

        String returnedMessage = doctorServ.assignSpecialization(doctorId, specializationId);

        if (returnedMessage.equals("Specialization assigned successfully")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        } else if (returnedMessage.equals("Specialization already assigned")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value = "/{doctorId}/specialization/{specializationId}")
    public ResponseEntity<?> removeSpecialization(
            @PathVariable UUID doctorId,
            @PathVariable UUID specializationId) {

        String returnedMessage = doctorServ.removeSpecialization(doctorId, specializationId);

        if (returnedMessage.equals("Specialization removed successfully")) {
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }
}