package kigali.clinic.rw.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kigali.clinic.rw.domain.Doctor;
import kigali.clinic.rw.domain.Specialization;
import kigali.clinic.rw.repository.DoctorRepository;
import kigali.clinic.rw.repository.SpecializationRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private SpecializationRepository specializationRepo;


    // A doctor can be created together with its specializations: "specializations":[{"id":"..."}]
    @Transactional
    public String saveDoctor(Doctor doctor){

        List<Specialization> resolved = new ArrayList<>();

        if(doctor.getSpecializations() != null){
            for(Specialization s : doctor.getSpecializations()){

                Specialization existing = (s.getId() == null) ? null : specializationRepo.findById(s.getId()).orElse(null);

                if(existing == null){
                    return "Specialization not found";
                }

                resolved.add(existing);
            }
        }

        doctor.setSpecializations(resolved);
        doctorRepo.save(doctor);

        return "Doctor saved successfully";
    }

    public List<Doctor> getAllDoctors(){
        return doctorRepo.findAll();
    }

    public Doctor getDoctorById(UUID id){
        return doctorRepo.findById(id).orElse(null);
    }

    public String updateDoctor(UUID id, Doctor doctor){

        Doctor existingDoctor = doctorRepo.findById(id).orElse(null);

        if(existingDoctor == null){
            return "Doctor not found";
        }

        existingDoctor.setFirstName(doctor.getFirstName());
        existingDoctor.setLastName(doctor.getLastName());
        existingDoctor.setDateOfBirth(doctor.getDateOfBirth());

        doctorRepo.save(existingDoctor);

        return "Doctor updated successfully";
    }

    public String deleteDoctor(UUID id){

        if(!doctorRepo.existsById(id)){
            return "Doctor not found";
        }

        doctorRepo.deleteById(id);

        return "Doctor deleted successfully";
    }

    // ---- Many-to-Many: Doctor <-> Specialization ----

    @Transactional
    public String assignSpecialization(UUID doctorId, UUID specializationId){

        Doctor doctor = doctorRepo.findById(doctorId).orElse(null);
        if(doctor == null){
            return "Doctor not found";
        }

        Specialization specialization = specializationRepo.findById(specializationId).orElse(null);
        if(specialization == null){
            return "Specialization not found";
        }

        boolean alreadyAssigned = doctor.getSpecializations().stream()
                .anyMatch(s -> s.getId().equals(specializationId));
        if(alreadyAssigned){
            return "Specialization already assigned";
        }

        doctor.getSpecializations().add(specialization);

        return "Specialization assigned successfully";
    }

    @Transactional
    public String removeSpecialization(UUID doctorId, UUID specializationId){

        Doctor doctor = doctorRepo.findById(doctorId).orElse(null);
        if(doctor == null){
            return "Doctor not found";
        }

        boolean removed = doctor.getSpecializations().removeIf(s -> s.getId().equals(specializationId));
        if(!removed){
            return "Specialization not found";
        }

        return "Specialization removed successfully";
    }

}
