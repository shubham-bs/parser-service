package com.shubham.parserservice.service;

import com.shubham.parserservice.dto.ParsedExpenseDto;

public interface SmsParserService {

    ParsedExpenseDto parse(String message);
}