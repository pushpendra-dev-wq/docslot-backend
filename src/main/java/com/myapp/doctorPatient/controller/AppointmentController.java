package com.myapp.doctorPatient.controller;

import com.myapp.doctorPatient.dto.AppointmentRequestDto;
import com.myapp.doctorPatient.dto.AppointmentResponseDto;
import com.myapp.doctorPatient.services.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentResponseDto> createAppointment(@Valid @RequestBody AppointmentRequestDto appointment){
        AppointmentResponseDto savedAppointment =  appointmentService.createAppointment(appointment);

       return ResponseEntity.status(HttpStatus.CREATED).body(savedAppointment);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointmentOfPatient(@PathVariable Long patientId){
       List<AppointmentResponseDto> listOfAppointment =  appointmentService.getAllAppointmentOfPatient(patientId);

        return ResponseEntity.status(HttpStatus.OK).body(listOfAppointment);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponseDto> getAppointmentDetail(@PathVariable Long id){
        AppointmentResponseDto appointment = appointmentService.getAppointmentDetail(id);

        return ResponseEntity.status(HttpStatus.OK).body(appointment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelAppointment(@PathVariable Long id){
          appointmentService.cancelAppointment(id);
          return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
