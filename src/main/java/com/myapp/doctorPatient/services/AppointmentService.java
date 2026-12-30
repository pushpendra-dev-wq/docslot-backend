package com.myapp.doctorPatient.services;

import com.myapp.doctorPatient.dto.AppointmentRequestDto;
import com.myapp.doctorPatient.dto.AppointmentResponseDto;
import com.myapp.doctorPatient.entities.Appointment;
import com.myapp.doctorPatient.entities.Patient;
import com.myapp.doctorPatient.entities.Slot;
import com.myapp.doctorPatient.entities.SlotStatus;
import com.myapp.doctorPatient.exception.AppointNotFoundException;
import com.myapp.doctorPatient.exception.PatientNotFoundException;
import com.myapp.doctorPatient.exception.SlotAlreadyBookedException;
import com.myapp.doctorPatient.exception.SlotNotFoundException;
import com.myapp.doctorPatient.repository.AppointmentRepository;
import com.myapp.doctorPatient.repository.PatientRepository;
import com.myapp.doctorPatient.repository.SlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

  private final AppointmentRepository appointmentRepository;
  private final SlotRepository slotRepository;
  private final PatientRepository patientRepository;

@Transactional
    public AppointmentResponseDto createAppointment(AppointmentRequestDto appointment,String loggedInEmail){

             Patient patient =  patientRepository.findByUser_Email(loggedInEmail).orElseThrow(() ->new PatientNotFoundException("The patient with id : "));

       // Patient patient =  patientRepository.findById(appointment.getPatientId()).orElseThrow(() ->new PatientNotFoundException("The patient with id : "+ appointment.getPatientId()));
         Slot slot =    slotRepository.findByIdWithLock(appointment.getSlotId()).orElseThrow(() -> new SlotNotFoundException("Slot not found with id : "+ appointment.getSlotId() ));

    if (slot.getStatus() != SlotStatus.AVAILABLE) {
        throw new SlotAlreadyBookedException("The slot is not available" + appointment.getSlotId() + "and ststus is "+ slot.getStatus() );
    }

        slot.setStatus(SlotStatus.BOOKED);
        slotRepository.save(slot);


          Appointment newAppointment =  new Appointment();
             newAppointment.setPatient(patient);
             newAppointment.setSlot(slot);
             newAppointment.setDisease(appointment.getDisease());

             appointmentRepository.save(newAppointment);

       return new AppointmentResponseDto(
                newAppointment.getId(),
                newAppointment.getPatient().getName(),
                newAppointment.getSlot().getDoctor().getName(),
                newAppointment.getSlot().getDate(),
                newAppointment.getSlot().getStartTime(),
                newAppointment.getSlot().getEndTime()
        );
    }


    public List<AppointmentResponseDto> getAllAppointmentOfPatient(String loggedInEmail){

                 Patient patient  =    patientRepository.findByUser_Email(loggedInEmail).orElseThrow(() ->new PatientNotFoundException("The patient with id : "));

      List<Appointment> appointments = appointmentRepository.findAllByPatient_Id(patient.getId());
        List<AppointmentResponseDto> appointmentResponseDtos = new ArrayList<>();


      for(Appointment app : appointments){
         appointmentResponseDtos.add(changeToDto(app));
      }
            return appointmentResponseDtos;
    }


    private AppointmentResponseDto changeToDto(Appointment newAppointment){
          return new AppointmentResponseDto(
                  newAppointment.getId(),
                  newAppointment.getPatient().getName(),
                  newAppointment.getSlot().getDoctor().getName(),
                  newAppointment.getSlot().getDate(),
                  newAppointment.getSlot().getStartTime(),
                  newAppointment.getSlot().getEndTime() );
    }


    public AppointmentResponseDto getAppointmentDetail(Long id,String loggedInEmail) {



      Appointment app =   appointmentRepository.findById(id).orElseThrow(()->new AppointNotFoundException("The appointment Not found with id : "));

          String appointmentOwner = app.getPatient().getUser().getEmail();

             if(!appointmentOwner.equals(loggedInEmail)){
                 throw new AccessDeniedException("You are not authorised to view this appointment");
             }


          return changeToDto(app);

    }

  @Transactional
    public void cancelAppointment(Long id,String loggedInEmail) {

       Appointment appt =  appointmentRepository.findById(id).orElseThrow(()-> new AppointNotFoundException("Appointment Not Found with id : "+ id));


           String appointmentOwner = appt.getPatient().getUser().getEmail();

      if (!appointmentOwner.equals(loggedInEmail)) {
          throw new AccessDeniedException(
                  "You are not authorised to cancel this appointment"
          );
      }


           Slot s =    slotRepository.findByIdWithLock(appt.getSlot().getId()).orElseThrow(() -> new SlotNotFoundException("Slot not found with id : "+ appt.getSlot().getId()));
       
       
            s.setStatus(SlotStatus.AVAILABLE);

            appointmentRepository.deleteById(id);
             slotRepository.save(s);

    }
}
