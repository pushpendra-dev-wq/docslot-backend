package com.myapp.doctorPatient.services;


import com.myapp.doctorPatient.dto.LoginRequestDto;
import com.myapp.doctorPatient.dto.LoginResponseDto;
import com.myapp.doctorPatient.dto.UserRequestDto;
import com.myapp.doctorPatient.dto.UserResponseDto;
import com.myapp.doctorPatient.entities.Patient;
import com.myapp.doctorPatient.entities.Role;
import com.myapp.doctorPatient.entities.User;
import com.myapp.doctorPatient.exception.InvalidCredentialException;
import com.myapp.doctorPatient.exception.UserAlreadyExistException;
import com.myapp.doctorPatient.repository.PatientRepository;
import com.myapp.doctorPatient.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository userRepository;
  private final PatientRepository patientRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;

   @Transactional
    public UserResponseDto registerUser(UserRequestDto user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistException("The user already present with email : " + user.getEmail());
        }


        User newUser = new User();
        newUser.setEmail(user.getEmail());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));
        newUser.setRole(Role.PATIENT);

        User savedUser = userRepository.save(newUser);

        Patient patient = new Patient();
        patient.setName(user.getName());
        patient.setEmail(user.getEmail());
        patient.setCity(user.getCity());
        patient.setUser(savedUser);
        patientRepository.save(patient);

        return  new UserResponseDto(
                 savedUser.getId(),
                patient.getName(),
                patient.getEmail(),
                patient.getCity(),
                savedUser.getRole()
        );
    }


    public LoginResponseDto loginMethod(LoginRequestDto dto){

       User savedUser =  userRepository.findByEmail(dto.getEmail()).orElseThrow(()->new InvalidCredentialException("Invalid email or password "));
             if(!passwordEncoder.matches(dto.getPassword(), savedUser.getPassword())){
                throw  new InvalidCredentialException("Invalid email or password ");
             }

             String token  = jwtService.generateToken(savedUser);



              return new LoginResponseDto(
                      savedUser.getEmail(),
                      savedUser.getRole(),
                      token
              );
    }



}
