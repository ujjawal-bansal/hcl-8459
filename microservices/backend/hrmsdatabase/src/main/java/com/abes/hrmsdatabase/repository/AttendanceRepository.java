package com.abes.hrmsdatabase.repository;

import com.abes.hrmsdatabase.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    boolean existsByEmployee_IdAndAttendance(Long id, LocalDate date);
    Optional<Attendance> findByEmployee_IdAndAttendance(Long id, LocalDate date);
    @Query("select count(distinct a.attendance) from Attendance a where a.employee.id = :id and a.attendance between :from and :to")
    long countDistinctAttendanceDays(@Param("id") Long id, @Param("from") LocalDate from, @Param("to") LocalDate to);
}
