package com.abes.hrmsdatabase.service;

import com.abes.hrmsdatabase.model.Attendance;
import com.abes.hrmsdatabase.model.Employee;
import com.abes.hrmsdatabase.model.MonthlyAttendanceResponse;
import com.abes.hrmsdatabase.repository.AttendanceRepository;
import com.abes.hrmsdatabase.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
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
    @Autowired
    private AttendanceRepository attendanceRepository;
    @Autowired
    private EmployeeRepository employeeRepository;

    public String markAttendance(Attendance attendance) {
        if (attendance.getEmployee() == null || attendance.getEmployee().getId() == null) return "Employee doesn't exist";
        Long employeeId = attendance.getEmployee().getId();
        if (!employeeRepository.existsById(employeeId)) return "Employee doesn't exist";
        LocalDate today = LocalDate.now();
        if (attendanceRepository.existsByEmployee_IdAndAttendance(employeeId, today)) return "Attendance already marked";
        attendance.setAttendancedate(today);
        attendance.setInTime(LocalDateTime.now());
        attendance.setOutTime(null);
        attendanceRepository.save(attendance);
        return "Attendance marked successfully";
    }

    public List<Attendance> getAllAttendance() { return attendanceRepository.findAll(); }

    public String markOutTime(Long empId) {
        Optional<Attendance> attendanceOpt = attendanceRepository.findByEmployee_IdAndAttendance(empId, LocalDate.now());
        if (attendanceOpt.isEmpty()) return "Attendance not found for today";
        Attendance attendance = attendanceOpt.get();
        attendance.setOutTime(LocalDateTime.now());
        attendanceRepository.save(attendance);
        return "Out time marked successfully";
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
