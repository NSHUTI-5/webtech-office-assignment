package kigali.clinic.rw.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kigali.clinic.rw.domain.Office;
import kigali.clinic.rw.repository.OfficeRepository;

@Service
public class OfficeService {

    @Autowired
    private OfficeRepository officeRepo;

    public String saveOffice(Office office) {
        Office existing = officeRepo.findByOfficeNumber(office.getOfficeNumber());
        if (existing != null) {
            return "Office is already exist";
        }
        officeRepo.save(office);
        return "Office saved successfully";
    }

    public List<Office> getAllOffices() {
        return officeRepo.findAll();
    }

    public Office getOfficeById(UUID id) {
        return officeRepo.findById(id).orElse(null);
    }

    public String updateOffice(UUID id, Office office) {
        if (officeRepo.existsById(id)) {
            office.setId(id); // Ensure the ID stays the same
            officeRepo.save(office);
            return "Office updated successfully";
        }
        return "Office not found";
    }

    public String deleteOffice(UUID id) {
        if (officeRepo.existsById(id)) {
            officeRepo.deleteById(id);
            return "Office deleted successfully";
        }
        return "Office not found";
    }

    // ✅ NEW METHOD FOR REACT
    public String deleteOfficeByNumber(int officeNumber) {
        Office office = officeRepo.findByOfficeNumber(officeNumber);
        if (office != null) {
            officeRepo.delete(office);
            return "Office deleted successfully";
        }
        return "Office not found";
    }
}