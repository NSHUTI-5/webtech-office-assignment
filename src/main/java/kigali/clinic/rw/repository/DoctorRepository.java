package kigali.clinic.rw.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kigali.clinic.rw.domain.Doctor;

@Repository 
public interface DoctorRepository extends JpaRepository<Doctor, UUID> {

    List<Doctor> findByLastName(String lastName);

    // Doctors that have the given specialization (navigates Doctor.specializations)
    List<Doctor> findBySpecializationsId(UUID specializationId);
}
