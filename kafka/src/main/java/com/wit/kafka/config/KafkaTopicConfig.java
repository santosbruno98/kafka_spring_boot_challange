package com.wit.kafka.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaAdmin;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaTopicConfig {

    @Value(value="${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Bean 
    public KafkaAdmin kafkaAdmin() {
        Map<String, Object> configs = new HashMap<>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        return new KafkaAdmin(configs);
    }

    @Bean
    public NewTopic calculationRequestTopic() {
        // NewTopic(String topicName, int numPartitions, short replicationFactor)
        return new NewTopic("calculation-request", 1, (short) 1);
    }

    @Bean
    public NewTopic calculationResponseTopic() {
        return new NewTopic("calculation-response", 1, (short) 1);
    }
}

