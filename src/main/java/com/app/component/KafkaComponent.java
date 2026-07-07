package com.app.component;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaComponent {
    @KafkaListener(topics = "${kafka.name.topic}", groupId = "groupTest")
    public void getMessage(String message) {
        System.out.println("================= RECEBENDO A MENSAGEM =================");
        System.out.println("============== " +message);
        System.out.println("================= FIM RECEBENDO A MENSAGEM =================");
    }
}
