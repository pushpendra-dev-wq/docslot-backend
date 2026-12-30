package com.myapp.doctorPatient.controller;

import com.myapp.doctorPatient.dto.DoctorResponseDto;
import com.myapp.doctorPatient.entities.Doctor;
import com.myapp.doctorPatient.entities.Role;
import com.myapp.doctorPatient.services.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {


  private final  DoctorService doctorService;

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDto> getDoctorById(@PathVariable Long id){

           DoctorResponseDto b =     doctorService.getDoctorById(id);
                return ResponseEntity.status(HttpStatus.OK).body(b);
    }


    @GetMapping
    public ResponseEntity<List<DoctorResponseDto>> getAllDoctors(){

       List<DoctorResponseDto> doctors =  doctorService.getAllDoctors();

        return ResponseEntity.status(HttpStatus.OK).body(doctors);

    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponseDto> updateDoctor(@Valid @RequestBody Doctor doctor, @PathVariable Long id, Authentication authentication){

          String email =  authentication.getName();

         boolean isAdmin =  authentication.getAuthorities()
                   .stream()
                   .anyMatch(a-> a.getAuthority().equals("ROLE_ADMIN"));


        DoctorResponseDto updatedDoctor =   doctorService.updateDoctor(doctor,id,email,isAdmin);
      return ResponseEntity.status(HttpStatus.OK).body(updatedDoctor);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id, Authentication authentication){

            String loggedInEmail =  authentication.getName();
                    boolean IsAdmin =    authentication.getAuthorities()
                                         .stream()
                                                 .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

         doctorService.deleteDoctor(id,loggedInEmail,IsAdmin);

         return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

}



