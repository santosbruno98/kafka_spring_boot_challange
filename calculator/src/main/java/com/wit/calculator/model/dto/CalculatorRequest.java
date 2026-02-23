package com.wit.calculator.model;

import java.math.BigDecimal;

public record CalculatorRequest(
    String calculationId,
    String operation,
    BigDecimal a,
    BigDecimal b
) {}
