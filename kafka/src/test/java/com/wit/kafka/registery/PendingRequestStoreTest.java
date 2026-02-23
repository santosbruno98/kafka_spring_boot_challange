package com.wit.kafka.registery;

import com.wit.kafka.model.dto.CalculationResponse;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;

import static org.assertj.core.api.Assertions.*;

class PendingRequestStoreTest {

    private final PendingRequestStore store = new PendingRequestStore();

    @Test
    void register_returnsFuture() {
        CompletableFuture<CalculationResponse> future = store.register("id-1");
        assertThat(future).isNotNull().isNotDone();
    }

    @Test
    void complete_resolvesFuture() throws Exception {
        CompletableFuture<CalculationResponse> future = store.register("id-2");
        CalculationResponse response = new CalculationResponse("id-2", new BigDecimal("42"), null);
        store.complete(response);
        assertThat(future.get()).isEqualTo(response);
    }

    @Test
    void complete_unknownId_doesNotThrow() {
        CalculationResponse response = new CalculationResponse("unknown-id", null, "err");
        assertThatCode(() -> store.complete(response)).doesNotThrowAnyException();
    }
}
