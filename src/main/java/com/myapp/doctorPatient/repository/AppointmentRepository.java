package com.myapp.doctorPatient.repository;

import com.myapp.doctorPatient.entities.Appointment;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface AppointmentRepository extends JpaRepository<Appointment,Long> {

    @EntityGraph(attributePaths = {"patient","slot","slot.doctor"})
    List<Appointment> findAllByPatient_Id(Long patientId);




}
