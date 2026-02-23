package com.wit.calculator.service;

import com.wit.calculator.exception.DivisionByZeroException;
import com.wit.calculator.exception.InvalidOperationException;
import com.wit.calculator.model.CalculatorRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CalculatorServiceImplTest {

    private final CalculatorServiceImp service = new CalculatorServiceImp();

    @Test
    void sum() {
        assertThat(service.calculate(req("sum", "5", "3"))).isEqualByComparingTo("8");
    }

    @Test
    void subtract() {
        assertThat(service.calculate(req("subtract", "5", "3"))).isEqualByComparingTo("2");
    }

    @Test
    void multiply() {
        assertThat(service.calculate(req("multiply", "5", "3"))).isEqualByComparingTo("15");
    }

    @Test
    void divide() {
        assertThat(service.calculate(req("divide", "5", "3"))).isEqualByComparingTo("1.6666666667");
    }

    @Test
    void divideByZero() {
        assertThatThrownBy(() -> service.calculate(req("divide", "5", "0")))
            .isInstanceOf(DivisionByZeroException.class)
            .hasMessage("Division by zero is not allowed");
    }

    @Test
    void invalidOperation() {
        assertThatThrownBy(() -> service.calculate(req("invalid", "5", "3")))
            .isInstanceOf(InvalidOperationException.class)
            .hasMessageContaining("Operation not supported");
    }

    @Test
    void sumWithPrecisionSignedDecimal() {
        assertThat(service.calculate(req("sum", "5.1", "3.2"))).isEqualByComparingTo("8.3");
    }

    private CalculatorRequest req(String op, String a, String b) {
        return new CalculatorRequest(null, op, new BigDecimal(a), new BigDecimal(b));
    }
}
