package com.example.employee.logging;

import ch.qos.logback.classic.spi.ILoggingEvent;
import com.fasterxml.jackson.core.JsonGenerator;
import net.logstash.logback.composite.AbstractFieldJsonProvider;
import net.logstash.logback.composite.FieldNamesAware;
import net.logstash.logback.fieldnames.LogstashFieldNames;

import java.io.IOException;
import java.util.regex.Pattern;

public class MaskingJsonProvider extends AbstractFieldJsonProvider<ILoggingEvent>
        implements FieldNamesAware<LogstashFieldNames> {

    private static final String DEFAULT_FIELD_NAME = "message";

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("\\b(\\+?\\d[\\d\\s\\-\\.\\(\\)]{5,14}\\d)\\b");

    public MaskingJsonProvider() {
        setFieldName(DEFAULT_FIELD_NAME);
    }

    @Override
    public void writeTo(JsonGenerator generator, ILoggingEvent event) throws IOException {
        String message = event.getFormattedMessage();
        message = EMAIL_PATTERN.matcher(message).replaceAll("[EMAIL MASKED]");
        message = PHONE_PATTERN.matcher(message).replaceAll("[PHONE MASKED]");
        generator.writeStringField(getFieldName(), message);
    }

    @Override
    public void setFieldNames(LogstashFieldNames fieldNames) {
        setFieldName(fieldNames.getMessage());
    }
}
