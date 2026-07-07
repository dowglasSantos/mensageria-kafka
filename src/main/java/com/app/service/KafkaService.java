package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Value("${kafka.name.topic}")
    private String topic;

    public void sendMessage(String message) {
        kafkaTemplate.send(topic, message);
        System.out.println("============ ENVIANDO A MENSAGEM ============");
        System.out.println("============ " + message);
        System.out.println("============ FIM ENVIANDO A MENSAGEM ============");
    }
}
