package com.wit.rest.service;

import com.wit.kafka.model.dto.CalculationRequest;
import com.wit.kafka.model.dto.CalculationResponse;
import com.wit.kafka.producer.CalculationProducer;
import com.wit.kafka.registery.PendingRequestStore;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Slf4j
@Service
@RequiredArgsConstructor
public class CalculatorServiceImp implements CalculatorService {

    private final CalculationProducer calculationProducer;
    private final PendingRequestStore pendingRequestStore;

    @Override
    public CalculationResponse calculate(
        String operation,
        BigDecimal a,
        BigDecimal b,
        String calculationId
    ) {
        CompletableFuture<CalculationResponse> future = pendingRequestStore.register(calculationId);

        CalculationRequest request = new CalculationRequest(
            calculationId,
            operation,
            a,
            b
        );

        calculationProducer.sendRequest(request);
        log.info("Request sent, waiting for response: calculationId={}", calculationId);

        try {
            CalculationResponse response = future.get(10, TimeUnit.SECONDS);
            log.info("Response received: calculationId={}, result={}", calculationId, response.getResult());
            return response;
        } catch (TimeoutException e) {
            log.error("Timed out waiting for response: calculationId={}", calculationId);
            throw new RuntimeException("Request timed out", e);
        } catch (Exception e) {
            log.error("Error waiting for response: calculationId={}, error={}", calculationId, e.getMessage(), e);
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
