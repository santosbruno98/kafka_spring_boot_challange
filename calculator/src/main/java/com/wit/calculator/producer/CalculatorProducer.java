package com.wit.calculator.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import com.wit.calculator.model.CalculatorResponse;

@Slf4j
@Component
@RequiredArgsConstructor
public class CalculatorProducer {

    private static final String RESPONSE_TOPIC = "calculation-response";

    private final KafkaTemplate<String, Object> kafkaresponseTemplate;

    public void send(CalculatorResponse response) {
        log.info("Sending response: calculationId={}, result={}, error={}", response.calculationId(), response.result(), response.error());
        kafkaresponseTemplate.send(RESPONSE_TOPIC, response);
    }
}
