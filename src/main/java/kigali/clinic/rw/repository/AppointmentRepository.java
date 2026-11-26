package kigali.clinic.rw.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import kigali.clinic.rw.domain.Appointment;
import kigali.clinic.rw.domain.AppointmentStatus;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    // 1. DERIVED: all appointments of a doctor with a given status (e.g. PENDING), ordered by date.
    //    The slide says "...OrderByDateAsc", but the field in Appointment is "appointmentDate",
    //    so the derived name must use that property name.
    List<Appointment> findByDoctorIdAndStatusOrderByAppointmentDateAsc(UUID doctorId, AppointmentStatus status);

    // 2. JPQL: PENDING appointments whose date has passed -> patient name, doctor name, date.
    //    Each row is Object[] { patientName, doctorName, appointmentDate }
    //    (no DTO class, as requested for this assignment).
    @Query("""
            SELECT CONCAT(p.firstName, ' ', p.lastName),
                   CONCAT(d.firstName, ' ', d.lastName),
                   a.appointmentDate
            FROM Appointment a
            JOIN a.patient p
            JOIN a.doctor d
            WHERE a.status = kigali.clinic.rw.domain.AppointmentStatus.PENDING
              AND a.appointmentDate < CURRENT_DATE
            ORDER BY a.appointmentDate ASC
            """)
    List<Object[]> findOverduePendingAppointments();

    // 3. AGGREGATE: number of appointments per doctor, busiest first.
    //    Each row is Object[] { doctorId, firstName, lastName, appointmentCount }.
    //    LEFT JOIN keeps doctors that have 0 appointments.
    @Query("""
            SELECT d.id, d.firstName, d.lastName, COUNT(a)
            FROM Doctor d
            LEFT JOIN d.appointments a
            GROUP BY d.id, d.firstName, d.lastName
            ORDER BY COUNT(a) DESC
            """)
    List<Object[]> countAppointmentsPerDoctor();

    // 4. JOIN across 2 relationships: Appointment -> Doctor -> Specializations.
    //    Appointments of doctors that have the given specialization.
    @Query("""
            SELECT DISTINCT a
            FROM Appointment a
            JOIN a.doctor d
            JOIN d.specializations s
            WHERE s.name = :specializationName
            """)
    List<Appointment> findByDoctorSpecialization(@Param("specializationName") String specializationName);

    // 5. PAGINATION: appointments of a doctor, one page at a time.
    Page<Appointment> findByDoctorId(UUID doctorId, Pageable pageable);

    // Page 1 (index 0), 10 per page, sorted by date.
    default Page<Appointment> findFirstPageOfDoctor(UUID doctorId) {
        return findByDoctorId(doctorId, PageRequest.of(0, 10, Sort.by("appointmentDate").ascending()));
    }
}
