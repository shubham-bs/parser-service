package com.shubham.parserservice.kafka;

import com.shubham.parserservice.dto.ParsedExpenseDto;
import com.shubham.parserservice.dto.SmsEventDto;
import com.shubham.parserservice.service.AiSmsParserService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class SmsConsumer {

    private final AiSmsParserService aiSmsParserService;
    private final ParsedExpenseProducer parsedExpenseProducer;

    public SmsConsumer(
            AiSmsParserService aiSmsParserService,
            ParsedExpenseProducer parsedExpenseProducer) {

        this.aiSmsParserService = aiSmsParserService;
        this.parsedExpenseProducer = parsedExpenseProducer;
    }

    @KafkaListener(
            topics = "sms.received",
            groupId = "parser-group"
    )
    public void consume(SmsEventDto event) {

        ParsedExpenseDto parsed = aiSmsParserService.parse(event);

        if (parsed == null) {
            return;
        }

        parsedExpenseProducer.publish(parsed);
    }
}