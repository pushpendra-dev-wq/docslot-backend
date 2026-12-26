package com.myapp.doctorPatient.services;

import com.myapp.doctorPatient.dto.DoctorRequestDto;
import com.myapp.doctorPatient.dto.DoctorResponseDto;
import com.myapp.doctorPatient.entities.Doctor;
import com.myapp.doctorPatient.entities.Role;
import com.myapp.doctorPatient.entities.User;
import com.myapp.doctorPatient.exception.DoctorAlreadyExistException;
import com.myapp.doctorPatient.exception.DoctorNotFoundException;
import com.myapp.doctorPatient.exception.UserAlreadyExistException;
import com.myapp.doctorPatient.repository.DoctorRepository;
import com.myapp.doctorPatient.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DoctorService {// final variables ka constructor

    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;


    public Doctor getDoctorById(Long id) {

        return doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException("The doctor id : "+ id + " is not present"));
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor updateDoctor(Doctor doctor, Long id) {

        Doctor dbDoctor = doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException("This doctor with id : " + id + " is not present"));

        if (doctorRepository.existsByEmailAndIdNot(doctor.getEmail(), id)) {
            throw new DoctorAlreadyExistException("Email " + doctor.getEmail() + " already belongs to another doctor");
        }

        dbDoctor.setName(doctor.getName());
        dbDoctor.setCity(doctor.getCity());
        dbDoctor.setEmail(doctor.getEmail());
        dbDoctor.setHospitalName(doctor.getHospitalName());
        dbDoctor.setSpeciality(doctor.getSpeciality());
        return doctorRepository.save(dbDoctor);
    }

    public void deleteDoctor(Long id) {

        if (doctorRepository.existsById(id)) {
            doctorRepository.deleteById(id);
        } else {
            throw new DoctorNotFoundException("the doctor with id : " + id + " is not present");
        }
    }



    @Transactional
    public DoctorResponseDto createDoctorByAdmin(DoctorRequestDto doctorDto){

        if(doctorRepository.existsByEmail(doctorDto.getEmail())  || userRepository.existsByEmail(doctorDto.getEmail())){
            throw new UserAlreadyExistException("Doctor already exists : " + doctorDto.getEmail());
        }

        User newUser = new User();
        newUser.setEmail(doctorDto.getEmail());
        newUser.setRole(Role.DOCTOR);
        newUser.setPassword(passwordEncoder.encode(doctorDto.getPassword()));
         User savedUser =  userRepository.save(newUser);

        Doctor newDoctor = new Doctor();
            newDoctor.setName(doctorDto.getName());
            newDoctor.setEmail(doctorDto.getEmail());
            newDoctor.setHospitalName(doctorDto.getHospitalName());
            newDoctor.setCity(doctorDto.getCity());
            newDoctor.setSpeciality(doctorDto.getSpeciality());
            newDoctor.setUser(savedUser);
          Doctor savedDoctor =  doctorRepository.save(newDoctor);



             return new DoctorResponseDto(
                     savedDoctor.getId(),
                     savedDoctor.getName(),
                     savedDoctor.getEmail(),
                     savedDoctor.getHospitalName(),
                     savedDoctor.getCity(),
                     savedDoctor.getSpeciality()
             );

    }

}
