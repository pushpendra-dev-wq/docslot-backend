package com.myapp.doctorPatient.controller;

import com.myapp.doctorPatient.entities.Doctor;
import com.myapp.doctorPatient.services.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {


  private final  DoctorService doctorService;

    @PostMapping()
    public ResponseEntity<Doctor> addDoctor(@Valid @RequestBody Doctor doctor){

             Doctor i =     doctorService.addDoctor(doctor);

        return ResponseEntity.status(HttpStatus.CREATED).body(i);

    }


    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id){

           Doctor b =     doctorService.getDoctorById(id);
                return ResponseEntity.status(HttpStatus.OK).body(b);
    }


    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors(){

       List<Doctor> doctors =  doctorService.getAllDoctors();

        return ResponseEntity.status(HttpStatus.OK).body(doctors);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@Valid @RequestBody Doctor doctor, @PathVariable Long id){

      Doctor updatedDoctor =   doctorService.updateDoctor(doctor,id);
      return ResponseEntity.status(HttpStatus.OK).body(updatedDoctor);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id){
         doctorService.deleteDoctor(id);

         return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

}



