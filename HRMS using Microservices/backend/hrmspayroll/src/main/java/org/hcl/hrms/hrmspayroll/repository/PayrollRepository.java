package org.hcl.hrms.hrmspayroll.repository;

import org.hcl.hrms.hrmspayroll.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {
    List<Payroll> findByEmployeeIdOrderByYearDescMonthDesc(Long employeeId);
}
