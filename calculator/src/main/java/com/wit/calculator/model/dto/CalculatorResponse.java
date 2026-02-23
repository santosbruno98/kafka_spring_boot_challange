package com.wit.calculator.model;

import java.math.BigDecimal;

public record CalculatorResponse(
    String calculationId,
    BigDecimal result,
    String error
) {}
