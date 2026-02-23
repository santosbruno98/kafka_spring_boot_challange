package com.wit.kafka.registery;

import com.wit.kafka.model.dto.CalculationResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class PendingRequestStore {

    private final ConcurrentHashMap<String, CompletableFuture<CalculationResponse>> pendingRequests =
            new ConcurrentHashMap<>();

    public CompletableFuture<CalculationResponse> register(String calculationId) {
        CompletableFuture<CalculationResponse> future = new CompletableFuture<>();
        pendingRequests.put(calculationId, future);
        log.info("Registered pending request: calculationId={}", calculationId);
        return future;
    }

    public void complete(CalculationResponse response) {
        CompletableFuture<CalculationResponse> future = pendingRequests.remove(response.getCalculationId());
        if (future != null) {
            log.info("Completing future: calculationId={}", response.getCalculationId());
            future.complete(response);
        } else {
            log.warn("No pending future found for calculationId={} — response arrived too late or ID mismatch", response.getCalculationId());
        }
    }
}
