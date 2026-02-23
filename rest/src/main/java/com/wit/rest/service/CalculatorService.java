package com.wit.rest.service;

import com.wit.kafka.model.dto.CalculationResponse;

import java.math.BigDecimal;

public interface CalculatorService {
    CalculationResponse calculate(
        String operation,
        BigDecimal a,
        BigDecimal b,
        String calculationId
    );
}
