package br.com.treinaweb.twprojects.core.services.auth.dtos;

import br.com.treinaweb.twprojects.core.validators.Comparison;
import br.com.treinaweb.twprojects.core.validators.FieldsComparison;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldsComparison(
        field = "newPassword",
        fieldToCompare = "newPasswordConfirmation",
        fieldError = "newPasswordConfirmation",
        message = "As senhas não conferem",
        comparison = Comparison.EQUAL_TO
)
public class UpdatePasswordForm {
    @NotEmpty
    private String currentPassword;
    @NotEmpty
    private String password;
    @NotEmpty
    private String passwordConfirmation;

}
