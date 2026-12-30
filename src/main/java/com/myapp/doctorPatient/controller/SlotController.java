package com.myapp.doctorPatient.controller;

import com.myapp.doctorPatient.dto.SlotRequestDto;
import com.myapp.doctorPatient.dto.SlotResponseDto;
import com.myapp.doctorPatient.services.SlotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/slots")
@RequiredArgsConstructor
public class SlotController {

  private final SlotService slotService;

    @PostMapping()
    public ResponseEntity<SlotResponseDto> createSlot(@Valid @RequestBody SlotRequestDto slotRequestDto, Authentication authentication){

     String loggedInEmail = authentication.getName();

      SlotResponseDto savedSlot =   slotService.createSlot(slotRequestDto,loggedInEmail);
      return ResponseEntity.status(HttpStatus.CREATED).body(savedSlot);
    }

    @GetMapping("/available")
  public ResponseEntity<List<SlotResponseDto>> getAllAvailableSlots(@RequestParam Long doctorId, @RequestParam LocalDate date){
          List<SlotResponseDto> slotList =    slotService.getAvailableSlots(doctorId,date);
          return ResponseEntity.status(HttpStatus.OK).body(slotList);
    }


}
