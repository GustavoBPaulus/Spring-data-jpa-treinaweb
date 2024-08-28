package br.com.treinaweb.twprojects.web.employees.controllers;

import br.com.treinaweb.twprojects.config.PasswordEncoderConfig;
import br.com.treinaweb.twprojects.core.exceptions.EmployeeNotFoundException;
import br.com.treinaweb.twprojects.core.models.Employee;
import br.com.treinaweb.twprojects.core.repositories.EmployeeRepository;
import br.com.treinaweb.twprojects.core.repositories.PositionRepository;
import br.com.treinaweb.twprojects.web.employees.dtos.EmployeeForm;
import br.com.treinaweb.twprojects.web.employees.mappers.EmployeeMapper;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

@RequiredArgsConstructor
@Controller
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final PositionRepository positionRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public ModelAndView index(){
        var employees = employeeRepository.findAll()
                .stream()
                .map(employee -> employeeMapper.toEmployeeListItem(employee))
                .toList();
        var model = Map.of("employees", employees);

        return new ModelAndView("employees/index", model);
    }

    @GetMapping("/id")
    public ModelAndView details(@PathVariable Long id){
        var employee = employeeRepository.findById(id)
                .map(employeeMapper :: toEmployeeDetails)
                .orElseThrow(EmployeeNotFoundException :: new);
        var model = Map.of("employee", employee);

        return new ModelAndView("employees/details", model);
    }
    @GetMapping("/create")
    public ModelAndView create(){
        var positions = positionRepository.findAll();
        var model = Map.of("pageTitle","Cadastro de Funcionário",
                "employeeForm", EmployeeForm.builder()
                .build(),
                "positions",positions
        );
        return new ModelAndView("employees/form", model);
    }

    @PostMapping("/create")
    public String create(@Valid EmployeeForm employeeForm, BindingResult result, Model model){
        if(result.hasErrors()) {
            model.addAttribute("pageTitle", "Cadastro de funcionário");
            model.addAttribute("positions", positionRepository.findAll());
            return "employees/form";
        }
        var employee = employeeMapper.toEmployee(employeeForm);
        var passwordHash = passwordEncoder.encode("change-me");
        employee.setPassword(passwordHash);
        employeeRepository.save(employee);
        return "redirect:/employees";
    }
    @GetMapping("/edit/{id}")
    public ModelAndView edit(@PathVariable Long id){
        var employeeForm = employeeRepository.findById(id)
                .map(employeeMapper :: toEmployeeForm)
                .orElseThrow(EmployeeNotFoundException :: new);
        var positions = positionRepository.findAll();
        var model =  Map.of("pageTitle", "Edição de Funcionário",
                "employeeForm", employeeForm,
        "positions", positions);
        return new ModelAndView("employees/form", model);
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @Valid EmployeeForm employeeForm, BindingResult result, Model model){
        if(result.hasErrors()) {
            model.addAttribute("pageTitle", "Cadastro de funcionário");
            model.addAttribute("positions", positionRepository.findAll());
            return "employees/form";
        }
        var employee = employeeRepository.findById(id)
                .orElseThrow(EmployeeNotFoundException :: new);
        var employeeData = employeeMapper.toEmployee(employeeForm);
        //copiar o conteúdo de employeeData para employee, ignorando a propriedade id que é nula no employee form e a propriedade addres
        BeanUtils.copyProperties(employeeData, employee, "id", "password");

        employeeRepository.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        var employee = employeeRepository.findById(id)
                .orElseThrow(EmployeeNotFoundException :: new);
        employeeRepository.delete(employee);
        return "redirect:/employees";

    }
}
