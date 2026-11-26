package kigali.clinic.rw.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kigali.clinic.rw.domain.Doctor;
import kigali.clinic.rw.domain.Specialization;
import kigali.clinic.rw.service.SpecializationService;


@RestController
@RequestMapping (value = "/api/specialization")
public class SpecializationController {

    @Autowired
    private SpecializationService specializationServ;

    @PostMapping(value="/save")
    public ResponseEntity<?> saveSpecialization(@RequestBody Specialization specialization){

        String returnedMessage = specializationServ.saveSpecialization(specialization);

        if(returnedMessage.equals("Specialization saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Specialization already exists", HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value="/all")
    public ResponseEntity<List<Specialization>> getAllSpecializations(){
        return new ResponseEntity<>(specializationServ.getAllSpecializations(), HttpStatus.OK);
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<?> getSpecializationById(@PathVariable UUID id){

        Specialization specialization = specializationServ.getSpecializationById(id);

        if(specialization == null){
            return new ResponseEntity<>("Specialization not found", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(specialization, HttpStatus.OK);
    }

    @GetMapping(value="/{id}/doctors")
    public ResponseEntity<?> getDoctorsBySpecialization(@PathVariable UUID id){

        List<Doctor> doctors = specializationServ.getDoctorsBySpecialization(id);

        if(doctors == null){
            return new ResponseEntity<>("Specialization not found", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(doctors, HttpStatus.OK);
    }

    @PutMapping(value="/update/{id}")
    public ResponseEntity<?> updateSpecialization(@PathVariable UUID id, @RequestBody Specialization specialization){

        String returnedMessage = specializationServ.updateSpecialization(id, specialization);

        if(returnedMessage.equals("Specialization updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value="/delete/{id}")
    public ResponseEntity<?> deleteSpecialization(@PathVariable UUID id){

        String returnedMessage = specializationServ.deleteSpecialization(id);

        if(returnedMessage.equals("Specialization deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }
}
