package com.shubham.parserservice.kafka;

import com.shubham.parserservice.dto.ParsedExpenseDto;
import com.shubham.parserservice.dto.SmsEventDto;
import com.shubham.parserservice.service.SmsParserService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class SmsConsumer {

    private final SmsParserService smsParserService;

    public SmsConsumer(SmsParserService smsParserService) {
        this.smsParserService = smsParserService;
    }

    @KafkaListener(
            topics = "sms.received",
            groupId = "parser-group"
    )
    public void consume(SmsEventDto event) {

        ParsedExpenseDto parsed =
                smsParserService.parse(event.getMessage());

        parsed.setUserEmail(event.getUserEmail());

        System.out.println("Parsed expense:");
        System.out.println("Amount: " + parsed.getAmount());
        System.out.println("Merchant: " + parsed.getMerchant());
        System.out.println("Category: " + parsed.getCategory());
    }
}