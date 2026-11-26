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

import kigali.clinic.rw.domain.Patient;
import kigali.clinic.rw.service.PatientService;


@RestController 
@RequestMapping (value = "/api/patient")
public class PatientController {

    @Autowired 
    private PatientService patientServ;

    @PostMapping(value="/save")
    public ResponseEntity<?> savePatient(@RequestBody Patient patient){

        String returnedMessage = patientServ.savePatient(patient);

        if(returnedMessage.equals("Patient saved successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Patient already exists", HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value="/all")
    public ResponseEntity<List<Patient>> getAllPatients(){
        return new ResponseEntity<>(patientServ.getAllPatients(), HttpStatus.OK);
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<?> getPatientById(@PathVariable UUID id){

        Patient patient = patientServ.getPatientById(id);

        if(patient == null){
            return new ResponseEntity<>("Patient not found", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(patient, HttpStatus.OK);
    }

    @PutMapping(value="/update/{id}")
    public ResponseEntity<?> updatePatient(@PathVariable UUID id, @RequestBody Patient patient){

        String returnedMessage = patientServ.updatePatient(id, patient);

        if(returnedMessage.equals("Patient updated successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(value="/delete/{id}")
    public ResponseEntity<?> deletePatient(@PathVariable UUID id){

        String returnedMessage = patientServ.deletePatient(id);

        if(returnedMessage.equals("Patient deleted successfully")){
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        }
    }
}
