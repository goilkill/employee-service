package com.example.employee.logging;

import ch.qos.logback.classic.pattern.MessageConverter;
import ch.qos.logback.classic.spi.ILoggingEvent;

import java.util.regex.Pattern;

public class MaskingMessageConverter extends MessageConverter {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("\\b(\\+?\\d[\\d\\s\\-\\.\\(\\)]{5,14}\\d)\\b");

    @Override
    public String convert(ILoggingEvent event) {
        String message = super.convert(event);
        message = EMAIL_PATTERN.matcher(message).replaceAll("[EMAIL MASKED]");
        message = PHONE_PATTERN.matcher(message).replaceAll("[PHONE MASKED]");
        return message;
    }
}
