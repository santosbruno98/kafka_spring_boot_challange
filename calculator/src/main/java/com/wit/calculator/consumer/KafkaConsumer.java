package com.wit.calculator.consumer;

import com.wit.calculator.model.CalculatorRequest;
import com.wit.calculator.model.CalculatorResponse;
import com.wit.calculator.service.CalculatorService;
import com.wit.calculator.producer.CalculatorProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaConsumer {

    private final CalculatorService calculatorService;
    private final CalculatorProducer calculatorProducer;

    @KafkaListener(
        topics = "${kafka.topics.request}",
        groupId = "calculator-group"
    )
    public void consume(CalculatorRequest request) {
        MDC.put("calculationId", request.calculationId());
        log.info("Received request: operation={}, a={}, b={}", request.operation(), request.a(), request.b());
        try {
            BigDecimal result = calculatorService.calculate(request);
            log.info("Calculation result: {}", result);

            calculatorProducer.send(new CalculatorResponse(
                request.calculationId(),
                result,
                null
            ));

        } catch (Exception e) {
            log.error("Calculation failed: {}", e.getMessage(), e);
            calculatorProducer.send(new CalculatorResponse(
                request.calculationId(),
                null,
                e.getMessage()
            ));

        } finally {
            MDC.remove("calculationId");
        }
    }
}
