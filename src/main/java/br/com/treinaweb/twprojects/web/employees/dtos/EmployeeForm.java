package br.com.treinaweb.twprojects.web.employees.dtos;

import br.com.treinaweb.twprojects.core.validators.Age;
import br.com.treinaweb.twprojects.core.validators.Comparison;
import br.com.treinaweb.twprojects.core.validators.FieldsComparison;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.br.CPF;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldsComparison(
        field = "hireDate",
        fieldToCompare = "resignationDate",
        comparison = Comparison.LESS_THAN,
        message = "a data de demissão deve ser maior que a data de contratação",
        fieldError = "resignationDate"
)
public class EmployeeForm {
    @NotEmpty
    @Size(min = 3, max = 100)
    private String name;
    @Email
    @NotEmpty
    @Size(max = 255)
    private String email;
    @NotEmpty
    @Size(min = 15, max = 15)
    @Pattern(regexp = "\\(\\d{2}\\) \\d{5}-\\d{4}$", message = "deve estar no formato (00) 00000-0000")
    private String phone;
    @NotEmpty
    @Size(min = 14, max = 14)
    @CPF
    private String cpf;
    @Past
    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Age(min = 18, max = 100) //validação própria
    private LocalDate birthDate;

    @NotNull
    @PastOrPresent
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate hireDate;

    @PastOrPresent
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate resignationDate;

    @Valid
    private AddressForm address;

    @NotNull
    @Positive
    private Long positionId;


}
