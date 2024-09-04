package br.com.treinaweb.twprojects.web.auth.controllers;

import br.com.treinaweb.twprojects.core.repositories.EmployeeRepository;
import br.com.treinaweb.twprojects.core.services.auth.AuthenticatedUser;
import br.com.treinaweb.twprojects.core.services.auth.dtos.UpdatePasswordForm;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

@Controller

@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
private final PasswordEncoder passwordEncoder;
private final EmployeeRepository employeeRepository;

    @GetMapping
    public String login() {
        return "auth/login";
    }

    @GetMapping("/update-password")
    public ModelAndView updatePassword() {
        var model = Map.of("UpdatePasswordForm", new UpdatePasswordForm());
        return new ModelAndView("auth/update-password", model);
    }

    @PostMapping("/update-password")
    public String updatePassword(@ModelAttribute("UpdatePasswordForm") @Valid UpdatePasswordForm form, BindingResult bindingResult
    ,Authentication authentication) {

        if(bindingResult.hasErrors())
            return "auth/update-password";
        else {
         var employee =  ((AuthenticatedUser) authentication.getPrincipal()).getEmployee();
         var passwordMatches = passwordEncoder.matches(form.getCurrentPassword(), employee.getPassword());
         if (passwordMatches) {
             var newPasswordHash = passwordEncoder.encode(form.getCurrentPassword());
             employee.setPassword(newPasswordHash);
             employeeRepository.save(employee);
             return "redirect:/";
         }

            return "auth/update-password";
        }
    }
}
