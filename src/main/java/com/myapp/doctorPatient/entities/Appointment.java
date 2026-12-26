package com.myapp.doctorPatient.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Appointment {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @ManyToOne
    @JoinColumn(name="patient_id",nullable = false)
   private Patient patient;

     @OneToOne
     @JoinColumn(name = "slot_id",nullable = false)
     private  Slot slot;

     @NotBlank
    private String disease;
}
