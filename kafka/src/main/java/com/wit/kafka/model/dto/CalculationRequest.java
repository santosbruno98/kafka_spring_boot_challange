package com.wit.kafka.model.dto;

import java.math.BigDecimal;

public class CalculationRequest {

    private String calculationId;
    private String operation;
    private BigDecimal a;
    private BigDecimal b;

    public CalculationRequest() {}

    public CalculationRequest(String calculationId, String operation, BigDecimal a, BigDecimal b) {
        this.calculationId = calculationId;
        this.operation = operation;
        this.a = a;
        this.b = b;
    }

    public String getCalculationId() { return calculationId; }
    public void setCalculationId(String calculationId) { this.calculationId = calculationId; }

    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }

    public BigDecimal getA() { return a; }
    public void setA(BigDecimal a) { this.a = a; }

    public BigDecimal getB() { return b; }
    public void setB(BigDecimal b) { this.b = b; }
}
