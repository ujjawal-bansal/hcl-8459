package com.abes.hrmsdatabase.controller;

import com.abes.hrmsdatabase.model.Attendance;
import com.abes.hrmsdatabase.service.AttendanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
@RequestMapping("/v1/user/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/mark")
    public ResponseEntity<String> markAttendance(@RequestBody Attendance attendance) {
        return response(attendanceService.markAttendance(attendance));
    }

    @GetMapping("/all")
    public List<Attendance> getAllAttendance() {
        return attendanceService.getAllAttendance();
    }

    @PutMapping("/markOut")
    public ResponseEntity<String> markOutAttendance(@RequestParam Long empId) {
        return response(attendanceService.markOutTime(empId));
    }

    private ResponseEntity<String> response(AttendanceService.Result result) {
        return switch (result) {
            case MARKED -> ResponseEntity.ok("Attendance marked successfully");
            case ALREADY_MARKED -> ResponseEntity.status(HttpStatus.CONFLICT).body("Attendance already marked");
            case EMPLOYEE_MISSING -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee doesn't exist");
            case INVALID_EMPLOYEE -> ResponseEntity.badRequest().body("Employee Not Found");
            case CHECKED_OUT -> ResponseEntity.ok("Out time marked successfully");
            case NO_ATTENDANCE -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Attendance not found for today");
        };
    }
}
