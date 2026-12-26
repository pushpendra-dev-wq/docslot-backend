package com.myapp.doctorPatient.dto;

import com.myapp.doctorPatient.entities.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDto {

    private String email;
    private Role role;
    private String token;
}
