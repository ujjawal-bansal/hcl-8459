package com.abes.hrmsdatabase.controller;

import com.abes.hrmsdatabase.model.Attendance;
import com.abes.hrmsdatabase.model.MonthlyAttendanceResponse;
import com.abes.hrmsdatabase.service.AttendanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
@RequestMapping("/v1/user")
public class AttendanceController {
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping({"/api/attendance/markattendance", "/attendance/mark"})
    public ResponseEntity<String> markAttendance(@RequestBody Attendance attendance) {
        return response(attendanceService.markAttendance(attendance));
    }

    @GetMapping("/api/attendance/employee/{empId}/monthly")
    public MonthlyAttendanceResponse getMonthlyAttendance(@PathVariable long empId,
                                                           @RequestParam int month,
                                                           @RequestParam int year) {
        return attendanceService.getMonthlyAttendance(empId, month, year);
    }

    @GetMapping({"/attendance/all", "/api/attendance/all"})
    public List<Attendance> getAllAttendance() { return attendanceService.getAllAttendance(); }

    @PutMapping({"/attendance/markOut", "/api/attendance/markOut"})
    public ResponseEntity<String> markOutAttendance(@RequestParam Long empId) {
        return response(attendanceService.markOutTime(empId));
    }

    private ResponseEntity<String> response(AttendanceService.Result result) {
        return switch (result) {
            case MARKED -> ResponseEntity.ok("Attendance marked successfully");
            case ALREADY_MARKED -> ResponseEntity.status(HttpStatus.CONFLICT).body("Attendance already marked");
            case EMPLOYEE_MISSING -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee doesn't exist");
            case CHECKED_OUT -> ResponseEntity.ok("Out time marked successfully");
            case NO_ATTENDANCE -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Attendance not found for today");
        };
    }
}
