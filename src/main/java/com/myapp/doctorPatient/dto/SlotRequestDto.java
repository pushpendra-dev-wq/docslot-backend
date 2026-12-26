package com.myapp.doctorPatient.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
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
public class SlotRequestDto {

    @NotNull
    @FutureOrPresent(message = "The date should be present or Future only")
   private   LocalDate date;

    @NotNull
    private   LocalTime startTime;

    @NotNull
    private    LocalTime endTime;

    @NotNull
    private Long doctorId;

}
