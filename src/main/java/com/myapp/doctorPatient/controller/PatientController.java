package com.myapp.doctorPatient.controller;


import com.myapp.doctorPatient.dto.PatientResponseDto;
import com.myapp.doctorPatient.entities.Patient;
import com.myapp.doctorPatient.services.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;




    @GetMapping("/{id}")
    public ResponseEntity<PatientResponseDto> getPatient(@PathVariable Long id){
        PatientResponseDto patient  =  patientService.getPatient(id);
        return ResponseEntity.status(HttpStatus.OK).body(patient);
    }

    @GetMapping()
    public ResponseEntity<List<PatientResponseDto>> getAllPatient(){
       List<PatientResponseDto> ListOfPatients =   patientService.getAllPatients();
       return ResponseEntity.status(HttpStatus.OK).body(ListOfPatients);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id,Authentication authentication){

        String loggedInEmail =  authentication.getName();
        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));



        patientService.deletePatient(id,loggedInEmail,isAdmin);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDto> updatePatient(@Valid @RequestBody Patient patient , @PathVariable Long id, Authentication authentication){

       String loggedInEmail =  authentication.getName();
       boolean isAdmin = authentication.getAuthorities()
               .stream()
               .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        PatientResponseDto updatedPatient =   patientService.updatePatient(patient,id,loggedInEmail,isAdmin);

      return ResponseEntity.status(HttpStatus.OK).body(updatedPatient);

    }

}
