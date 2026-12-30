package com.abes.hrmsdatabase;

import com.abes.hrmsdatabase.controller.AttendanceController;
import com.abes.hrmsdatabase.model.Attendance;
import com.abes.hrmsdatabase.model.Employee;
import com.abes.hrmsdatabase.repository.AttendanceRepository;
import com.abes.hrmsdatabase.repository.EmployeeRepository;
import com.abes.hrmsdatabase.service.AttendanceService;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AttendanceControllerTest {
    private final AttendanceRepository records = mock(AttendanceRepository.class);
    private final EmployeeRepository employees = mock(EmployeeRepository.class);
    private final AttendanceController controller = new AttendanceController(new AttendanceService(records, employees));

    @Test
    void missingEmployeeAndDuplicatePreserveStatusWithoutSaving() {
        Attendance attendance = new Attendance();
        assertEquals(404, controller.markAttendance(attendance).getStatusCode().value());
        Employee employee = new Employee();
        employee.setId(7L);
        attendance.setEmployee(employee);
        assertEquals(404, controller.markAttendance(attendance).getStatusCode().value());
        when(employees.existsById(7L)).thenReturn(true);
        when(records.existsByEmployee_IdAndAttendance(eq(7L), any(LocalDate.class))).thenReturn(true);
        var response = controller.markAttendance(attendance);
        assertEquals(409, response.getStatusCode().value());
        assertEquals("Attendance already marked", response.getBody());
        verify(records, never()).save(any());
    }

    @Test
    void checkInAndCheckOutSaveTimes() {
        Employee employee = new Employee();
        employee.setId(7L);
        Attendance attendance = new Attendance();
        attendance.setEmployee(employee);
        when(employees.existsById(7L)).thenReturn(true);
        assertEquals("Attendance marked successfully", controller.markAttendance(attendance).getBody());
        assertNotNull(attendance.getInTime());
        assertNull(attendance.getOutTime());
        assertEquals(404, controller.markOutAttendance(7L).getStatusCode().value());
        when(records.findByEmployee_IdAndAttendance(eq(7L), any(LocalDate.class))).thenReturn(Optional.of(attendance));
        assertEquals("Out time marked successfully", controller.markOutAttendance(7L).getBody());
        assertNotNull(attendance.getOutTime());
        verify(records, times(2)).save(attendance);
    }
}
