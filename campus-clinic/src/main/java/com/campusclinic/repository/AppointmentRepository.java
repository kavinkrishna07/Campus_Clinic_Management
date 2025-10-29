package com.campusclinic.repository;

import com.campusclinic.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByUserUserId(Long userId);
    List<Appointment> findByDoctorDoctorId(Long doctorId);

    @Query("SELECT a FROM Appointment a WHERE a.doctor.doctorId = ?1 AND a.appointmentDate = ?2 AND a.appointmentTime = ?3 AND a.status != 'Cancelled'")
    List<Appointment> findConflictingAppointments(Long doctorId, LocalDate date, LocalTime time);

    List<Appointment> findByStatus(String status);
}