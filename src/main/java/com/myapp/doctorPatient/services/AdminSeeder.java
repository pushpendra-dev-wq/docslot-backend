package com.myapp.doctorPatient.services;


import com.myapp.doctorPatient.entities.Role;
import com.myapp.doctorPatient.entities.User;
import com.myapp.doctorPatient.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${admin.email}")
    private String email;

    @Value("${admin.password}")
    private String password;


    @Override
    public void run(String... args) throws Exception {

  if(userRepository.existsByEmail(email)){
      return;
  }

       User admin = new User();
  admin.setEmail(email);
  admin.setPassword(passwordEncoder.encode(password));
  admin.setRole(Role.ADMIN);
  userRepository.save(admin);

    }
}