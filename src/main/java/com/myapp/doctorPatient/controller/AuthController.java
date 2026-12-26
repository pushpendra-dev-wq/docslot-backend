package com.myapp.doctorPatient.controller;


import com.myapp.doctorPatient.dto.LoginRequestDto;
import com.myapp.doctorPatient.dto.LoginResponseDto;
import com.myapp.doctorPatient.dto.PatientRequestDto;
import com.myapp.doctorPatient.dto.PatientResponseDto;
import com.myapp.doctorPatient.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register/patient")
    public ResponseEntity<PatientResponseDto> registerPatient(@Valid @RequestBody PatientRequestDto user){

      PatientResponseDto savedUser = authService.registerUser(user);
     return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginMethod(@Valid @RequestBody LoginRequestDto dto){
        LoginResponseDto newDto =  authService.loginMethod(dto);
        return ResponseEntity.status(HttpStatus.OK).body(newDto);
    }
}
