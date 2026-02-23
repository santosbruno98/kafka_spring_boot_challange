package com.wit.rest.controller;

import com.wit.kafka.model.dto.CalculationResponse;
import com.wit.rest.service.CalculatorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CalculationController.class)
class CalculatorControllerTest {

    @Autowired MockMvc mockMvc;
    @MockBean CalculatorService calculatorService;

    @Test
    void sum_returnsOk() throws Exception {
        when(calculatorService.calculate(eq("sum"), any(), any(), any()))
            .thenReturn(new CalculationResponse("id", new BigDecimal("15"), null));

        mockMvc.perform(get("/sum?a=10&b=5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.result").value(15));
    }

    @Test
    void subtract_returnsOk() throws Exception {
        when(calculatorService.calculate(eq("subtract"), any(), any(), any()))
            .thenReturn(new CalculationResponse("id", new BigDecimal("5"), null));

        mockMvc.perform(get("/subtract?a=10&b=5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.result").value(5));
    }

    @Test
    void multiply_returnsOk() throws Exception {
        when(calculatorService.calculate(eq("multiply"), any(), any(), any()))
            .thenReturn(new CalculationResponse("id", new BigDecimal("50"), null));

        mockMvc.perform(get("/multiply?a=10&b=5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.result").value(50));
    }

    @Test
    void divide_returnsOk() throws Exception {
        when(calculatorService.calculate(eq("divide"), any(), any(), any()))
            .thenReturn(new CalculationResponse("id", new BigDecimal("2"), null));

        mockMvc.perform(get("/divide?a=10&b=5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.result").value(2));
    }

    @Test
    void calculationId_fromHeader_isPassedToService() throws Exception {
        when(calculatorService.calculate(any(), any(), any(), eq("test-id")))
            .thenReturn(new CalculationResponse("test-id", new BigDecimal("15"), null));

        mockMvc.perform(get("/sum?a=10&b=5").header("X-Calculation-ID", "test-id"))
            .andExpect(status().isOk());

        verify(calculatorService).calculate(any(), any(), any(), eq("test-id"));
    }

    @Test
    void serviceThrows_returns500WithError() throws Exception {
        when(calculatorService.calculate(any(), any(), any(), any()))
            .thenThrow(new RuntimeException("Request timed out"));

        mockMvc.perform(get("/sum?a=10&b=5"))
            .andExpect(status().isInternalServerError())
            .andExpect(jsonPath("$.error").value("Request timed out"));
    }
}
