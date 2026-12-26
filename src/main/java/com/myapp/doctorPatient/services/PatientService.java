package com.myapp.doctorPatient.services;

import com.myapp.doctorPatient.entities.Patient;
import com.myapp.doctorPatient.exception.PatientAlreadyExistException;
import com.myapp.doctorPatient.exception.PatientNotFoundException;
import com.myapp.doctorPatient.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public Patient addPatient(Patient patient) {

        if( patientRepository.existsByEmail(patient.getEmail())){
            throw new PatientAlreadyExistException("This patient email: " + patient.getEmail() + " is already present");
        }

               return  patientRepository.save(patient);
    }

    public Patient getPatient(Long id) {

        return patientRepository.findById(id)
                .orElseThrow( () -> new PatientNotFoundException("The patient with id :" + id + " is not available"));

    }


    public List<Patient> getAllPatients(){
        return patientRepository.findAll();
    }

    public void deletePatient(Long id){

        patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("The patient with id : "+id+" is not present"));
            patientRepository.deleteById(id);
               }


    public Patient updatePatient( Patient patient, Long id) {

           Patient availablePatient =      patientRepository.findById(id).orElseThrow(()-> new PatientNotFoundException("The patient not Found id: "+id ));


        if( patientRepository.existsByEmailAndIdNot(patient.getEmail(),id)){
            throw new PatientAlreadyExistException("This Email already exists : "+ patient.getEmail());

        }else{

            availablePatient.setName(patient.getName());
            availablePatient.setEmail(patient.getEmail());
            availablePatient.setCity(patient.getCity());

            return patientRepository.save(availablePatient);
             }


    }
}
