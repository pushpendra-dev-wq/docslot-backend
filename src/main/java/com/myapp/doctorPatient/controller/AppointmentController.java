package com.myapp.doctorPatient.controller;

import com.myapp.doctorPatient.dto.AppointmentRequestDto;
import com.myapp.doctorPatient.dto.AppointmentResponseDto;
import com.myapp.doctorPatient.services.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentResponseDto> createAppointment(@Valid @RequestBody AppointmentRequestDto appointment, Authentication authentication){

             String loggedInEmail = authentication.getName();

        AppointmentResponseDto savedAppointment =  appointmentService.createAppointment(appointment,loggedInEmail);

       return ResponseEntity.status(HttpStatus.CREATED).body(savedAppointment);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointmentOfPatient(@PathVariable Long patientId,Authentication authentication){

         String loggedInEmail =   authentication.getName();

       List<AppointmentResponseDto> listOfAppointment =  appointmentService.getAllAppointmentOfPatient(loggedInEmail);

        return ResponseEntity.status(HttpStatus.OK).body(listOfAppointment);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponseDto> getAppointmentDetail(@PathVariable Long id,Authentication authentication){

      String loggedInEmail =  authentication.getName();

        AppointmentResponseDto appointment = appointmentService.getAppointmentDetail(id,loggedInEmail);

        return ResponseEntity.status(HttpStatus.OK).body(appointment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelAppointment(@PathVariable Long id,Authentication authentication){

      String loggedInEmail = authentication.getName();

          appointmentService.cancelAppointment(id,loggedInEmail);
          return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
