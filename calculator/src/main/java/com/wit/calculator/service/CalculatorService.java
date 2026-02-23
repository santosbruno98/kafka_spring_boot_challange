package com.wit.calculator.service;

import com.wit.calculator.model.CalculatorRequest;

import java.math.BigDecimal;

public interface CalculatorService {
    BigDecimal calculate(CalculatorRequest request);
}
