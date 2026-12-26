package com.myapp.doctorPatient.controller;


import com.myapp.doctorPatient.entities.Patient;
import com.myapp.doctorPatient.services.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;


    @PostMapping()
    public ResponseEntity<Patient> addPatient(@Valid @RequestBody Patient patient){

      Patient savedPatient =   patientService.addPatient(patient);
      return ResponseEntity.status(HttpStatus.CREATED).body(savedPatient);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatient(@PathVariable Long id){
        Patient patient  =  patientService.getPatient(id);
        return ResponseEntity.status(HttpStatus.OK).body(patient);
    }

    @GetMapping()
    public ResponseEntity<List<Patient>> getAllPatient(){
       List<Patient> ListOfPatients =   patientService.getAllPatients();
       return ResponseEntity.status(HttpStatus.OK).body(ListOfPatients);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id){
            patientService.deletePatient(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@Valid @RequestBody Patient patient , @PathVariable Long id){
      Patient updatedPatient =   patientService.updatePatient(patient,id);

      return ResponseEntity.status(HttpStatus.OK).body(updatedPatient);

    }

}
