package org.abes.hrms.service;

import org.springframework.stereotype.Service;

@Service
public class CalculationService {
    public int sum() {
        return 20 + 40;
    }

    public double squareRoot() {
        return Math.sqrt(200);
    }
}
