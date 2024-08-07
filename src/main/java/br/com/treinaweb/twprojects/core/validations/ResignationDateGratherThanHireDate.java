package br.com.treinaweb.twprojects.core.validations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
//type pode usar numa classe
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ResignationDateGratherThanHireDateValidator.class)
public @interface ResignationDateGratherThanHireDate {
    String message() default "a data de demissão deve ser posterior a data de admissão";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};



}
