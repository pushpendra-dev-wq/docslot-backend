package com.myapp.doctorPatient.services;

import com.myapp.doctorPatient.dto.PatientResponseDto;
import com.myapp.doctorPatient.entities.Patient;
import com.myapp.doctorPatient.exception.PatientAlreadyExistException;
import com.myapp.doctorPatient.exception.PatientNotFoundException;
import com.myapp.doctorPatient.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;



    public PatientResponseDto getPatient(Long id) {

        Patient savedPatient =  patientRepository.findById(id)
                .orElseThrow( () -> new PatientNotFoundException("The patient with id :" + id + " is not available"));

         return changeToDto(savedPatient);
    }


    public List<PatientResponseDto> getAllPatients(){
        List<Patient> patientLists = patientRepository.findAll();
       List<PatientResponseDto> dtoList =  new ArrayList<>();
       for(Patient p : patientLists){
           dtoList.add(changeToDto(p));
       }
       return  dtoList;
    }

    public void deletePatient(Long id){

        patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("The patient with id : "+id+" is not present"));
            patientRepository.deleteById(id);
               }


    public PatientResponseDto updatePatient( Patient patient, Long id) {

           Patient availablePatient =      patientRepository.findById(id).orElseThrow(()-> new PatientNotFoundException("The patient not Found id: "+id ));


        if( patientRepository.existsByEmailAndIdNot(patient.getEmail(),id)){
            throw new PatientAlreadyExistException("This Email already exists : "+ patient.getEmail());

        }else{

            availablePatient.setName(patient.getName());
            availablePatient.setEmail(patient.getEmail());
            availablePatient.setCity(patient.getCity());

            Patient updatedPatient =  patientRepository.save(availablePatient);
            return changeToDto(updatedPatient);
             }


    }

    private PatientResponseDto changeToDto(Patient p){
         return new PatientResponseDto(
                 p.getId(),
                 p.getName(),
                 p.getEmail(),
                 p.getCity()
         );
    }
}
