package com.wit.kafka.model.dto;
//TODO: look into maybe change the name of this file, it is getting confusing since calculator module also has CalculationResponse
import java.math.BigDecimal;

public class CalculationResponse {

    private String calculationId;
    private BigDecimal result;
    private String error;

    public CalculationResponse() {}

    public CalculationResponse(String calculationId, BigDecimal result, String error) {
        this.calculationId = calculationId;
        this.result = result;
        this.error = error;
    }

    public String getCalculationId() { return calculationId; }
    public void setCalculationId(String calculationId) { this.calculationId = calculationId; }

    public BigDecimal getResult() { return result; }
    public void setResult(BigDecimal result) { this.result = result; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
}
