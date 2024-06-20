package br.com.treinaweb.twprojects.web.positions.controllers;

import br.com.treinaweb.twprojects.core.exceptions.PositionNotFoundException;
import br.com.treinaweb.twprojects.core.models.Position;
import br.com.treinaweb.twprojects.core.repositories.PositionRepository;
import br.com.treinaweb.twprojects.web.positions.dtos.PositionForm;
import br.com.treinaweb.twprojects.web.positions.dtos.PositionListItem;
import br.com.treinaweb.twprojects.web.positions.mappers.PositionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/positions")
public class PositionController {
    private final PositionMapper positionMapper;
    private final PositionRepository positionRepository;

    @GetMapping
    public ModelAndView index(){
        List<PositionListItem> positions = positionRepository.findAll()
                .stream()
                .map(positionMapper :: toPositionListItem)
                .toList();
        var model = Map.of("positions", positions);
        return new ModelAndView("positions/index", model);
    }

    @GetMapping("/create")
    public ModelAndView create(){
        var model = Map.of("pageTitle","Cadastrar Cargo",
                "positionForm", PositionForm.builder().build());

        return new ModelAndView("positions/form", model);
    }
    @PostMapping("/create")
    public String create(PositionForm positionForm){
        var position = positionMapper.toPosition(positionForm);
        positionRepository.save(position);
        return "redirect:/positions";
    }

    @GetMapping("/edit/{id}")
    public ModelAndView edit(@PathVariable Long id){
        var positionForm = positionRepository.findById(id)
                .map(positionMapper :: toPositionForm)
                .orElseThrow(PositionNotFoundException :: new);
        var model = Map.of("pageTitle", "Editar Cargo",
                "Position Form", positionForm
        );

        return new ModelAndView("positions/form", model);
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, PositionForm positionForm){
        var positionToUpdate = positionRepository.findById(id)
                .orElseThrow(PositionNotFoundException :: new);
        var positionData = positionMapper.toPosition(positionForm);
        //copia o conteúdo de positionForm para para positionToUpdate, mantendo o id da entidade recuperada
        BeanUtils.copyProperties(positionData,positionToUpdate, "id");
        positionRepository.save(positionToUpdate);

        return "redirect:/positions";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        var position = positionRepository.findById(id)
                .orElseThrow(PositionNotFoundException :: new);
        positionRepository.delete(position);
        return "redirect:/positions";
    }
}
