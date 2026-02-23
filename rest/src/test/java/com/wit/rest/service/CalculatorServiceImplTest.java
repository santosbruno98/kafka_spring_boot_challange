package com.wit.rest.service;

import com.wit.kafka.model.dto.CalculationResponse;
import com.wit.kafka.producer.CalculationProducer;
import com.wit.kafka.registery.PendingRequestStore;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeoutException;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalculatorServiceImplTest {

    @Mock CalculationProducer calculationProducer;
    @Mock PendingRequestStore pendingRequestStore;
    @InjectMocks CalculatorServiceImp service;

    @Test
    void calculate_registersAndReturnsResponse() throws Exception {
        CompletableFuture<CalculationResponse> future = new CompletableFuture<>();
        CalculationResponse expected = new CalculationResponse("id-1", new BigDecimal("15"), null);
        when(pendingRequestStore.register("id-1")).thenReturn(future);

        new Thread(() -> {
            try { Thread.sleep(50); } catch (InterruptedException ignored) {}
            future.complete(expected);
        }).start();

        CalculationResponse result = service.calculate("multiply", new BigDecimal("5"), new BigDecimal("3"), "id-1");
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculate_timesOut_throwsRuntimeException() {
        CompletableFuture<CalculationResponse> future = new CompletableFuture<>();
        when(pendingRequestStore.register(any())).thenReturn(future);

        future.completeExceptionally(new TimeoutException("timed out"));

        assertThatThrownBy(() ->
            service.calculate("sum", BigDecimal.ONE, BigDecimal.ONE, "id-timeout")
        ).isInstanceOf(RuntimeException.class);
    }
}
