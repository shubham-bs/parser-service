package com.shubham.parserservice;

import com.shubham.parserservice.dto.ParsedExpenseDto;
import com.shubham.parserservice.service.SmsParserServiceImpl;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SmsParserServiceImplTest {

    private final SmsParserServiceImpl parser = new SmsParserServiceImpl();

    @Test
    void shouldParseAmazonExpense() {

        String message = "Spent ₹450.50 at Amazon on headphones";

        ParsedExpenseDto result = parser.parse(message);

        assertEquals(new BigDecimal("450.50"), result.getAmount());
        assertEquals("Amazon", result.getMerchant());
        assertEquals("Shopping", result.getCategory());
    }
}