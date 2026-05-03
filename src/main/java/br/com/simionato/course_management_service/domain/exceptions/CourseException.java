package br.com.simionato.course_management_service.domain.exceptions;

import br.com.simionato.course_management_service.domain.exceptions.enums.CourseErrorCode;

public class CourseException extends RuntimeException {

    private String errorCode;

    public CourseException(CourseErrorCode courseErrorCode, Object... args){
        super(courseErrorCode.formatMessage(args));
        this.errorCode = courseErrorCode.getCode();

    }
}
