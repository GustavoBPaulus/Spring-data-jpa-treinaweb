package br.com.treinaweb.twprojects.core.validations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class AgeValidator implements ConstraintValidator<Age, LocalDate> {
    private int min;
    private int max;

    @Override
    public boolean isValid(LocalDate value, ConstraintValidatorContext constraintValidatorContext) {
        if (value == null) return true;
        var today = LocalDate.now();
        var age = value.getYear() - today.getYear();
        if (value.getDayOfYear() < today.getDayOfYear())
            age --;

        return age >= min && age <= max;
    }

    @Override
    public void initialize(Age constraintAnnotation) {
        min = constraintAnnotation.min();
        max = constraintAnnotation.max();
        validateParams();
    }

    private void validateParams() {
        if (min < 0 || max < 0 ) {
           throw new IllegalArgumentException("O valor não pode ser negativo");
        } if(min > max){
            throw new IllegalArgumentException("O valor minimo não pode ser maior que o maximo");
        }

    }
}
