package com.app.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {
    @Value("${kafka.name.topic}")
    private String topic;

    @Bean
    public NewTopic newTopic() {
        return (TopicBuilder.name(topic).partitions(2).replicas(3).build());
    }
}
