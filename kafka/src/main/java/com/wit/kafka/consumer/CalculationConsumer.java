package com.wit.kafka.consumer;

import com.wit.kafka.model.dto.CalculationResponse;
import com.wit.kafka.registery.PendingRequestStore;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;


@Slf4j
@Component
@RequiredArgsConstructor
public class CalculationConsumer {

    private final PendingRequestStore pendingRequestStore;

    @KafkaListener(topics = "calculation-response", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(CalculationResponse response) {
        MDC.put("calculationId", response.getCalculationId());
        try {
            log.info(
                "Received response: calculationId={}, result={}, error={}",
                 response.getCalculationId(), response.getResult(), response.getError());
            pendingRequestStore.complete(response);
        } catch (Exception e) {
            log.error(
                "Error processing response: calculationId={}, error={}",
                 response.getCalculationId(), e.getMessage(), e
                 );
            pendingRequestStore.complete(
                new CalculationResponse(
                    response.getCalculationId(), null, e.getMessage())
                    );
        } finally {
            MDC.remove("calculationId");
        }
    }
}
