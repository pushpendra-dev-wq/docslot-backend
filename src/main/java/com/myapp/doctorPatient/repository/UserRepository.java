package com.myapp.doctorPatient.repository;

import com.myapp.doctorPatient.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    boolean existsByEmail(String str);

    Optional<User> findByEmail(String email);

}
