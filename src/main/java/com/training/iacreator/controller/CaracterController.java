package com.training.iacreator.controller;

import com.training.iacreator.model.Caracter;
import com.training.iacreator.service.CaracterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("caracters")
@Slf4j
public class CaracterController {


    private final CaracterService caracterService;
    private final MessageSource messageSource;

    @GetMapping
    public String index(Model model){
        List<Caracter> caracters = caracterService.findAllCaracters();
        model.addAttribute("caracters", caracters);
        log.info("Fazendo lista de caracters");
        return "index";
    }

    @GetMapping("/new")
    public String form(Model model){
        return "new";
    }

    @PostMapping("/new")
    public String create(@Valid Caracter caracter, BindingResult result, RedirectAttributes redirect){

        if (result.hasErrors()) return "new";

        String message = messageSource.getMessage("caracter.create.success", null, LocaleContextHolder.getLocale());
        caracterService.save(caracter);
        redirect.addFlashAttribute("message", message);
        return "redirect:/caracters";
    }

}
