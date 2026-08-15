package com.shubham.parserservice.kafka;

import com.shubham.parserservice.dto.SmsEventDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class SmsConsumer {

    @KafkaListener(
            topics = "sms.received",
            groupId = "parser-group"
    )
    public void consume(SmsEventDto event) {
        System.out.println("Received SMS: " + event.getMessage());
    }
}