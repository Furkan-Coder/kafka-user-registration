package com.example.consumer.exception;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.KafkaException;
import org.apache.kafka.common.errors.SerializationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalKafkaExceptionHandler {

    @ExceptionHandler(KafkaException.class)
    public void handleKafkaException(KafkaException ex) {
        log.error("Failure Reason - KafkaException: {}", ex.getMessage(), ex);
    }

    @ExceptionHandler(SerializationException.class)
    public void handleSerializationException(SerializationException ex) {
        log.error("Failure Reason - SerializationException: {}", ex.getMessage(), ex);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public void handleIllegalArgumentException(IllegalArgumentException ex) {
        log.error("Failure Reason - IllegalArgumentException: {}", ex.getMessage(), ex);
    }

    @ExceptionHandler(RuntimeException.class)
    public void handleRuntimeException(RuntimeException ex) {
        log.error("Failure Reason - RuntimeException: {}", ex.getMessage(), ex);
    }
}
