package com.myapp.doctorPatient.repository;

import com.myapp.doctorPatient.entities.Slot;
import com.myapp.doctorPatient.entities.SlotStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SlotRepository extends JpaRepository<Slot,Long> {


    boolean existsByDoctorIdAndDateAndStartTimeLessThanAndEndTimeGreaterThan(Long doctorId, LocalDate date, LocalTime NewEndTime, LocalTime NewStartTime);


    List<Slot> findAllByDoctor_IdAndDateAndStatus(Long doctorId, LocalDate date, SlotStatus slotStatus);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Slot s WHERE s.id = :slotId")
    Optional<Slot> findByIdWithLock(@Param("slotId") Long slotId);


}
