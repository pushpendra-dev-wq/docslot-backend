package com.myapp.doctorPatient.controller;


import com.myapp.doctorPatient.dto.DoctorRegistrationRequestDto;
import com.myapp.doctorPatient.services.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final DoctorService doctorService;

    @PostMapping("/register/doctor")
    public ResponseEntity<String> registerDoctor(@Valid @RequestBody DoctorRegistrationRequestDto dto){
        String msg = doctorService.createDoctorByAdmin(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(msg);
    }


}
