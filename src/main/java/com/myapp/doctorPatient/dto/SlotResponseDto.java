package com.myapp.doctorPatient.dto;

import com.myapp.doctorPatient.entities.SlotStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SlotResponseDto {

    private    Long id;

    private    LocalDate date;

    private  LocalTime startTime;

    private   LocalTime endTime;

    private    Long doctorId;

    private    SlotStatus status;
}
