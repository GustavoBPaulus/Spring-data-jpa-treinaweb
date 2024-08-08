package br.com.treinaweb.twprojects.core.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.BeanUtils;

public class FieldsComparisonValidator implements ConstraintValidator<FieldsComparison, Object> {
    String field;
    String fieldToCompare;
    String fieldError;
    private Comparison comparison;


    @Override
    public boolean isValid(Object value, ConstraintValidatorContext constraintValidatorContext) {
        if(value == null)
            return true;
        var field1 = BeanUtils.getPropertyDescriptor(value.getClass(), field);
        var field2 = BeanUtils.getPropertyDescriptor(value.getClass(), fieldToCompare);
        if (field1 == null || field2 == null)
            throw new IllegalArgumentException("Os campos devem existir na classe");
        //parou nos 13 minutos do vídeo
        var value1

    }

    public void initialize(FieldsComparison constraintAnnotation) {
        field = constraintAnnotation.field();
        fieldToCompare = constraintAnnotation.fieldToCompare();
        fieldError  = constraintAnnotation.fieldError();
        comparison = constraintAnnotation.comparison();
    }

}
