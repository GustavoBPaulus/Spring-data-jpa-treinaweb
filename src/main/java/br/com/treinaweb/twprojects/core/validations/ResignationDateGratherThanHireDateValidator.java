package br.com.treinaweb.twprojects.core.validations;

import br.com.treinaweb.twprojects.web.employees.dtos.EmployeeForm;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ResignationDateGratherThanHireDateValidator
        implements ConstraintValidator<ResignationDateGratherThanHireDate, EmployeeForm> {
    private String message;

    @Override
    public boolean isValid(EmployeeForm employeeForm, ConstraintValidatorContext constraintValidatorContext) {
        if (employeeForm == null)
           return true;
        if(employeeForm.getHireDate() == null || employeeForm.getResignationDate() == null)
            return true;

        constraintValidatorContext.disableDefaultConstraintViolation();
        constraintValidatorContext.buildConstraintViolationWithTemplate(message)
                .addPropertyNode("resignationDate").addConstraintViolation();
        return employeeForm.getResignationDate().isAfter(employeeForm.getHireDate());
    }

    @Override
    public void initialize(ResignationDateGratherThanHireDate constraintAnnotation) {
        message = constraintAnnotation.message();
    }
}
