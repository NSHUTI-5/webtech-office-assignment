package kigali.clinic.rw.service;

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
public class SpecializationService {

    @Autowired
    private SpecializationRepository specializationRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    public String saveSpecialization(Specialization specialization){

        specializationRepo.save(specialization);

        return "Specialization saved successfully";
    }

    public List<Specialization> getAllSpecializations(){
        return specializationRepo.findAll();
    }

    public Specialization getSpecializationById(UUID id){
        return specializationRepo.findById(id).orElse(null);
    }

    // Many-to-Many: all doctors having this specialization (null if the specialization does not exist)
    public List<Doctor> getDoctorsBySpecialization(UUID id){

        if(!specializationRepo.existsById(id)){
            return null;
        }

        return doctorRepo.findBySpecializationsId(id);
    }

    public String updateSpecialization(UUID id, Specialization specialization){

        Specialization existingSpecialization = specializationRepo.findById(id).orElse(null);

        if(existingSpecialization == null){
            return "Specialization not found";
        }

        existingSpecialization.setName(specialization.getName());

        specializationRepo.save(existingSpecialization);

        return "Specialization updated successfully";
    }

    // Doctor owns the join table, so the links must be removed from the doctors' side first
    @Transactional
    public String deleteSpecialization(UUID id){

        Specialization existingSpecialization = specializationRepo.findById(id).orElse(null);

        if(existingSpecialization == null){
            return "Specialization not found";
        }

        for(Doctor doctor : existingSpecialization.getDoctors()){
            doctor.getSpecializations().removeIf(s -> s.getId().equals(id));
        }

        specializationRepo.delete(existingSpecialization);

        return "Specialization deleted successfully";
    }

}
