package br.com.simionato.course_management_service.domain.model;

import br.com.simionato.course_management_service.domain.exceptions.CourseException;
import br.com.simionato.course_management_service.domain.exceptions.enums.CourseErrorCode;
import io.micrometer.common.util.StringUtils;
import io.netty.util.internal.StringUtil;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Course {
    private String degree;
    private String type;
    private String area;
    private String name;
    private Integer semesters;
    private String price;

    public Course(String degree, String type, String area, String name, Integer semesters, String price){

        validate(price);

        this.degree = degree;
        this.type = type;
        this.area = area;
        this.name = name;
        this.semesters = semesters;
        this.price = price;
    }

    private static void validate(String price) {
//        StringUtils.isBlank(price) ? null :
        validatePrice(price);
    }

    private static void validatePrice(String price) throws CourseException {
        throw new BigDecimal(price).compareTo(BigDecimal.ZERO) > 0 ? null : new CourseException(CourseErrorCode.INVALID_PRICE);
    }
}
