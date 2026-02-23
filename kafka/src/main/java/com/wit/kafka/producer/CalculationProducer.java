package com.wit.kafka.producer;

import com.wit.kafka.model.dto.CalculationRequest;
import com.wit.kafka.model.dto.CalculationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CalculationProducer {

    private static final String REQUEST_TOPIC = "calculation-request";
    private static final String RESPONSE_TOPIC = "calculation-response";

    private final KafkaTemplate<String, CalculationRequest> requestTemplate;
    private final KafkaTemplate<String, CalculationResponse> responseTemplate;

    public void sendRequest(CalculationRequest request) {
        log.info("Sending request: calculationId={}, operation={}", request.getCalculationId(), request.getOperation());
        requestTemplate.send(REQUEST_TOPIC, request);
    }

    public void sendResponse(CalculationResponse response) {
        log.info("Sending response: calculationId={}, result={}", response.getCalculationId(), response.getResult());
        responseTemplate.send(RESPONSE_TOPIC, response);
    }
}
