package br.com.treinaweb.twprojects.core.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ClientEmailUniqueValidator.class)
public @interface ClientEmailUnique {

    String message() default "O email informado já existe";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
