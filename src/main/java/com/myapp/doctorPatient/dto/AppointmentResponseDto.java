package com.myapp.doctorPatient.dto;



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
public class AppointmentResponseDto {

    private Long id;
    private String patientName;
    private String doctorName;
    private  LocalDate date;
    private  LocalTime startTime;
    private LocalTime endTime;

}
