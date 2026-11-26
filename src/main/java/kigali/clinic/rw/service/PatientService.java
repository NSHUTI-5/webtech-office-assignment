package kigali.clinic.rw.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kigali.clinic.rw.domain.Patient;
import kigali.clinic.rw.repository.PatientRepository;

@Service 
public class PatientService {

    @Autowired 
    private PatientRepository patientRepo;


    public String savePatient(Patient patient){

        patientRepo.save(patient);

        return "Patient saved successfully";
    }

    public List<Patient> getAllPatients(){
        return patientRepo.findAll();
    }

    public Patient getPatientById(UUID id){
        return patientRepo.findById(id).orElse(null);
    }

    public String updatePatient(UUID id, Patient patient){

        Patient existingPatient = patientRepo.findById(id).orElse(null);

        if(existingPatient == null){
            return "Patient not found";
        }

        existingPatient.setFirstName(patient.getFirstName());
        existingPatient.setLastName(patient.getLastName());
        existingPatient.setDateOfBirth(patient.getDateOfBirth());

        patientRepo.save(existingPatient);

        return "Patient updated successfully";
    }

    public String deletePatient(UUID id){

        if(!patientRepo.existsById(id)){
            return "Patient not found";
        }

        patientRepo.deleteById(id);

        return "Patient deleted successfully";
    }

}
