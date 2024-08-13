package br.com.treinaweb.twprojects.core.validators;

import br.com.treinaweb.twprojects.core.repositories.ClientRepository;
import br.com.treinaweb.twprojects.core.services.http.HttpService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.springframework.web.servlet.HandlerMapping;

import java.util.Map;

@RequiredArgsConstructor
public class ClientEmailUniqueValidator implements ConstraintValidator<ClientEmailUnique, String> {
    private final ClientRepository clientRepository;
    private final HttpService httpService;

    @Override
    public void initialize(ClientEmailUnique constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if(value == null) {
            return true;
        }
        var id = httpService.getPathVariable("id", Long.class);
        if(id.isPresent()){
            return clientRepository.findByEmailAndIdNot(value, id.get()).isEmpty();
        }

         return clientRepository.findByEmail(value).isEmpty();
    }
}
