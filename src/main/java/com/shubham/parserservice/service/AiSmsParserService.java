package com.shubham.parserservice.service;

import com.shubham.parserservice.dto.ParsedExpenseDto;
import com.shubham.parserservice.dto.SmsEventDto;

public interface AiSmsParserService {

    ParsedExpenseDto parse(SmsEventDto event);
}