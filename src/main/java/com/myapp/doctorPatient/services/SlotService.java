package com.myapp.doctorPatient.services;

import com.myapp.doctorPatient.dto.SlotRequestDto;
import com.myapp.doctorPatient.dto.SlotResponseDto;
import com.myapp.doctorPatient.entities.Doctor;
import com.myapp.doctorPatient.entities.Slot;
import com.myapp.doctorPatient.entities.SlotStatus;
import com.myapp.doctorPatient.exception.DoctorNotFoundException;
import com.myapp.doctorPatient.exception.StartAndEndTimeException;
import com.myapp.doctorPatient.exception.TimeOverlapException;
import com.myapp.doctorPatient.repository.DoctorRepository;
import com.myapp.doctorPatient.repository.SlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SlotService {

 private final SlotRepository slotRepository;
 private final DoctorRepository doctorRepository;

    public SlotResponseDto createSlot(SlotRequestDto slotRequestDto) {

        if(!slotRequestDto.getStartTime().isBefore(slotRequestDto.getEndTime())){
            throw new StartAndEndTimeException("Doctor already has a slot overlapping with this time on" + slotRequestDto.toString());
        }

      Doctor doctor =  doctorRepository.findById(slotRequestDto.getDoctorId())
                .orElseThrow(() -> new DoctorNotFoundException("Not Found the doctor with Id : "+ slotRequestDto.getDoctorId()));


       boolean timeOverlap = slotRepository.existsByDoctorIdAndDateAndStartTimeLessThanAndEndTimeGreaterThan(slotRequestDto.getDoctorId(),
                                                        slotRequestDto.getDate(),
                                                        slotRequestDto.getEndTime(),
                                                        slotRequestDto.getStartTime());

               if(timeOverlap){
                   throw new TimeOverlapException("These time is already booked , please select another time");
               }

         Slot newSlot = new Slot();
         newSlot.setDate(slotRequestDto.getDate());
         newSlot.setStartTime(slotRequestDto.getStartTime());
         newSlot.setEndTime(slotRequestDto.getEndTime());
         newSlot.setDoctor(doctor);
         newSlot.setStatus(SlotStatus.AVAILABLE);

          Slot savedSlot = slotRepository.save(newSlot);
          return  slotToSlotResponseDto(savedSlot);

    }


    public List<SlotResponseDto> getAvailableSlots(Long doctorId, LocalDate date) {

        doctorRepository.findById(doctorId).orElseThrow(() -> new DoctorNotFoundException("Not Found the Doctor with id : " + doctorId));

        List<Slot> slotList = slotRepository.findAllByDoctor_IdAndDateAndStatus(doctorId, date, SlotStatus.AVAILABLE);
        List<SlotResponseDto> slotResponseDtoList = new ArrayList<>();

        for(Slot slot: slotList){
        slotResponseDtoList.add(slotToSlotResponseDto(slot));
        }
        return slotResponseDtoList;
    }


    public Slot updateSlot(Slot slot){
      return  slotRepository.save(slot);
    }

    private SlotResponseDto slotToSlotResponseDto(Slot slot){
        SlotResponseDto slotResponseDto = new SlotResponseDto(
                slot.getId(), slot.getDate(),slot.getStartTime(),
                slot.getEndTime(),slot.getDoctor().getId(),
                slot.getStatus()
        );
        return slotResponseDto;
    }







}
