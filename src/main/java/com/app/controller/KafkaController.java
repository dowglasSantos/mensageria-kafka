package com.app.controller;

import com.app.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/eventos")
public class KafkaController {
    @Autowired
    private KafkaService kafkaService;

    @PostMapping
    public void sendToMessage(@RequestBody String message){
        kafkaService.sendMessage(message);
    }
}
