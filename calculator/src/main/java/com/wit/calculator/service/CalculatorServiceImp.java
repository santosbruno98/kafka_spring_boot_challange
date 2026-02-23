package com.wit.calculator.service;

import com.wit.calculator.model.CalculatorRequest;
import com.wit.calculator.exception.DivisionByZeroException;
import com.wit.calculator.exception.InvalidOperationException;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;


@Slf4j
@Service
public class CalculatorServiceImp implements CalculatorService {

    @Override
    public BigDecimal calculate(CalculatorRequest request) {
        BigDecimal a = request.a();
        BigDecimal b = request.b();
        
        log.info(
            "Calculating request: operation={}, a={}, b={}",
                request.operation(), a, b
            );

        BigDecimal result = switch(request.operation()) {
            case "sum" -> a.add(b);
            case "subtract" -> a.subtract(b);
            case "multiply" -> a.multiply(b);
            case "divide" -> {
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new DivisionByZeroException(
                        "Division by zero is not allowed"
                    );
                }
                yield a.divide(b, 10, RoundingMode.HALF_UP);
            }
            default -> throw new InvalidOperationException(
                "Operation not supported",
                request.operation()
            );
        };

        log.info(
            "Calculation result: operation={}, a={}, b={}, result={}",
                request.operation(), a, b, result
            );
        return result;
    }
}
