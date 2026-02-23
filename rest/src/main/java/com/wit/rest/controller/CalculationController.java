package com.wit.rest.controller;

import com.wit.kafka.model.dto.CalculationResponse;
import com.wit.rest.service.CalculatorService;
import lombok.RequiredArgsConstructor;
import org.slf4j.MDC;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
public class CalculationController {

    private final CalculatorService calculatorService;

    @GetMapping("/sum")
    public ResponseEntity<CalculationResponse> sum(
            @RequestParam BigDecimal a,
            @RequestParam BigDecimal b,
            @RequestHeader(value = "X-Calculation-ID", required = false) String calculationId) {

        String id = (calculationId != null && !calculationId.isBlank()) ? calculationId : UUID.randomUUID().toString();
        MDC.put("calculationId", id);
        try {
            log.info("Received request: operation=sum, a={}, b={}", a, b);

            CalculationResponse response = calculatorService.calculate("sum", a, b, id);
            return ResponseEntity.ok()
                .header("X-Calculation-ID", id)
                .body(response);

        } catch (Exception e) {
            log.error("Error calculating sum: a={}, b={}", a, b, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .header("X-Calculation-ID", id)
                .body(new CalculationResponse(id, null, e.getMessage()));
        } finally {
            MDC.remove("calculationId");
        }
    }

    @GetMapping("/subtract")
    public ResponseEntity<CalculationResponse> subtract(
            @RequestParam BigDecimal a,
            @RequestParam BigDecimal b,
            @RequestHeader(value = "X-Calculation-ID", required = false) String calculationId) {

        String id = (calculationId != null && !calculationId.isBlank()) ? calculationId : UUID.randomUUID().toString();
        MDC.put("calculationId", id);
        try {
            log.info("Received request: operation=subtract, a={}, b={}", a, b);
            
            CalculationResponse response = calculatorService.calculate("subtract", a, b, id);
            return ResponseEntity.ok().header("X-Calculation-ID", id).body(response);
        
        } catch (Exception e) {
            log.error("Error calculating subtract: a={}, b={}", a, b, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .header("X-Calculation-ID", id)
                    .body(new CalculationResponse(id, null, e.getMessage()));
        } finally {
            MDC.remove("calculationId");
        }
    }

    @GetMapping("/multiply")
    public ResponseEntity<CalculationResponse> multiply(
            @RequestParam BigDecimal a,
            @RequestParam BigDecimal b,
            @RequestHeader(value = "X-Calculation-ID", required = false) String calculationId) {

        String id = (calculationId != null && !calculationId.isBlank()) ? calculationId : UUID.randomUUID().toString();
        MDC.put("calculationId", id);
        try {
            log.info("Received request: operation=multiply, a={}, b={}", a, b);
            
            CalculationResponse response = calculatorService.calculate("multiply", a, b, id);
            return ResponseEntity.ok().header("X-Calculation-ID", id).body(response);
        
        } catch (Exception e) {
            log.error("Error calculating multiply: a={}, b={}", a, b, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .header("X-Calculation-ID", id)
                .body(new CalculationResponse(id, null, e.getMessage()));
        } finally {
            MDC.remove("calculationId");
        }
    }

    @GetMapping("/divide")
    public ResponseEntity<CalculationResponse> divide(
            @RequestParam BigDecimal a,
            @RequestParam BigDecimal b,
            @RequestHeader(value = "X-Calculation-ID", required = false) String calculationId) {

        String id = (calculationId != null && !calculationId.isBlank()) ? calculationId : UUID.randomUUID().toString();
        MDC.put("calculationId", id);
        try {
            log.info("Received request: operation=divide, a={}, b={}", a, b);

            CalculationResponse response = calculatorService.calculate("divide", a, b, id);
            return ResponseEntity.ok()
                .header("X-Calculation-ID", id)
                .body(response);
        
        } catch (Exception e) {
            log.error("Error calculating divide: a={}, b={}", a, b, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .header("X-Calculation-ID", id)
                .body(new CalculationResponse(id, null, e.getMessage()));
        } finally {
            MDC.remove("calculationId");
        }
    }
}