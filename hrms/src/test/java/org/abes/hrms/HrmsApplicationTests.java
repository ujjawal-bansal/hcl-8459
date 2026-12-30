package org.abes.hrms;

import org.abes.hrms.controller.EmployeeController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class HrmsApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void calculatorResults(@Autowired EmployeeController controller) {
        assertEquals(60, controller.sum());
        assertEquals(Math.sqrt(200), controller.getSqRoot());
    }
}
