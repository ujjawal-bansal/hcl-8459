package com.abes.hrmsdatabase.service;

import com.abes.hrmsdatabase.model.Attendance;
import com.abes.hrmsdatabase.repository.AttendanceRepository;
import com.abes.hrmsdatabase.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceService(AttendanceRepository attendanceRepository, EmployeeRepository employeeRepository) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    public enum Result {
        MARKED, ALREADY_MARKED, EMPLOYEE_MISSING, INVALID_EMPLOYEE, CHECKED_OUT, NO_ATTENDANCE
    }

    public Result markAttendance(Attendance attendance) {
        if (attendance.getEmployee() == null) {
            return Result.INVALID_EMPLOYEE;
        }
        Long employeeId = attendance.getEmployee().getId();
        if (!employeeRepository.existsById(employeeId)) {
            return Result.EMPLOYEE_MISSING;
        }
        LocalDate today = LocalDate.now();
        if (attendanceRepository.existsByEmployee_IdAndAttendance(employeeId, today)) {
            return Result.ALREADY_MARKED;
        }
        attendance.setAttendancedate(today);
        attendance.setInTime(LocalDateTime.now());
        attendance.setOutTime(null);
        attendanceRepository.save(attendance);
        return Result.MARKED;
    }

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public Result markOutTime(Long empId) {
        Optional<Attendance> record = attendanceRepository.findByEmployee_IdAndAttendance(empId, LocalDate.now());
        if (record.isEmpty()) {
            return Result.NO_ATTENDANCE;
        }
        Attendance attendance = record.get();
        attendance.setOutTime(LocalDateTime.now());
        attendanceRepository.save(attendance);
        return Result.CHECKED_OUT;
    }
}
