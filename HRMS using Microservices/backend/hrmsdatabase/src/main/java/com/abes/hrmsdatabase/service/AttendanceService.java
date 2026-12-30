package com.abes.hrmsdatabase.service;

import com.abes.hrmsdatabase.model.Attendance;
import com.abes.hrmsdatabase.model.Employee;
import com.abes.hrmsdatabase.model.MonthlyAttendanceResponse;
import com.abes.hrmsdatabase.repository.AttendanceRepository;
import com.abes.hrmsdatabase.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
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
        MARKED, ALREADY_MARKED, EMPLOYEE_MISSING, CHECKED_OUT, NO_ATTENDANCE
    }

    public Result markAttendance(Attendance attendance) {
        if (attendance.getEmployee() == null || attendance.getEmployee().getId() == null) {
            return Result.EMPLOYEE_MISSING;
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

    public MonthlyAttendanceResponse getMonthlyAttendance(long employeeId, int month, int year) {
        if (month < 1 || month > 12 || year < 1) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Month must be 1-12 and year must be positive");
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
        YearMonth selectedMonth = YearMonth.of(year, month);
        long presentDays = attendanceRepository.countDistinctAttendanceDays(
                employeeId, selectedMonth.atDay(1), selectedMonth.atEndOfMonth());
        return new MonthlyAttendanceResponse(employee.getId(), employee.getName(), employee.getDesignation(), month, year, presentDays);
    }
}
