package com.myapp.doctorPatient.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity // particular class ko table banane ke liye
@AllArgsConstructor // Constructor for all the arguments
@NoArgsConstructor  // Contructor with Zero Argument
@Getter
@Setter
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;



   @NotBlank
   @Column(unique = true)
   @Email
    private String email;

    @NotBlank
    private String hospitalName;

    @NotBlank
    private String city;

    @NotBlank
    private String speciality;

    @OneToOne
    @JoinColumn(name="user_id")
     private User user;


}
