package br.com.simionato.course_management_service.domain.exceptions.enums;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.stream.Stream;

@Getter
public enum CourseErrorCode {

    INVALID_PRICE("INVALID_COURSE_PRICE", "course price must be bigger than zero.", HttpStatus.NOT_ACCEPTABLE);

    private final String code;
    private final String messageTemplate;
    private final HttpStatus status;

    CourseErrorCode(String code, String messageTemplate, HttpStatus status){
        this.code = code;
        this.messageTemplate = messageTemplate;
        this.status = status;
    }

    public String formatMessage(Object... args){
        return String.format(messageTemplate, args);
    }

    public static CourseErrorCode ofErrorCode(String errorCode){
        return Stream.of(values())
                .filter(value -> value.getCode().equals(errorCode))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid error code: " + errorCode));
    }
}
