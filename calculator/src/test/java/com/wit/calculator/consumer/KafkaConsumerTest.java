package com.wit.calculator.consumer;

import com.wit.calculator.exception.DivisionByZeroException;
import com.wit.calculator.model.CalculatorRequest;
import com.wit.calculator.model.CalculatorResponse;
import com.wit.calculator.producer.CalculatorProducer;
import com.wit.calculator.service.CalculatorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaConsumerTest {

    @Mock CalculatorService calculatorService;
    @Mock CalculatorProducer calculatorProducer;
    @InjectMocks KafkaConsumer kafkaConsumer;

    @Test
    void consume_validRequest_sendsSuccessResponse() {
        CalculatorRequest req = new CalculatorRequest("id-1", "multiply", new BigDecimal("5"), new BigDecimal("3"));
        when(calculatorService.calculate(req)).thenReturn(new BigDecimal("15"));

        kafkaConsumer.consume(req);

        ArgumentCaptor<CalculatorResponse> captor = ArgumentCaptor.forClass(CalculatorResponse.class);
        verify(calculatorProducer).send(captor.capture());
        assertThat(captor.getValue().result()).isEqualByComparingTo("15");
        assertThat(captor.getValue().error()).isNull();
    }

    @Test
    void consume_serviceThrows_sendsErrorResponse() {
        CalculatorRequest req = new CalculatorRequest("id-2", "divide", new BigDecimal("5"), BigDecimal.ZERO);
        when(calculatorService.calculate(req)).thenThrow(new DivisionByZeroException("Division by zero is not allowed"));

        kafkaConsumer.consume(req);

        ArgumentCaptor<CalculatorResponse> captor = ArgumentCaptor.forClass(CalculatorResponse.class);
        verify(calculatorProducer).send(captor.capture());
        assertThat(captor.getValue().result()).isNull();
        assertThat(captor.getValue().error()).isEqualTo("Division by zero is not allowed");
    }
}
