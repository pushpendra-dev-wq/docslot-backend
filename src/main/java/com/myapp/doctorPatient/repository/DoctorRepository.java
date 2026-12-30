package com.myapp.doctorPatient.repository;

import com.myapp.doctorPatient.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {

     Optional<Doctor> findByEmail(String email);  // already public hoti he interface methods,

      boolean  existsByEmail(String email);
      boolean existsByEmailAndIdNot(String Email,Long id);

    Optional<Doctor> findByUser_Email(String email);


}
// optional isliye taki agr email nhi mila to ye Optioanl.empty return krr dega
//  Nulpointer exception ka khatra nhi hoga
//or hm jpaRe..<Kis entity ka repo he, uski primary Id ka type kya he