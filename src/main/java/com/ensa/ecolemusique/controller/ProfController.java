package com.ensa.ecolemusique.controller;

import com.ensa.ecolemusique.entity.Prof;
import com.ensa.ecolemusique.service.ProfService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/profs")
@RequiredArgsConstructor
public class ProfController {

    private final ProfService profService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("profs", profService.findAll());
        return "profs/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("prof", new Prof());
        return "profs/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("prof", profService.findById(id));
        return "profs/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Prof prof,
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "profs/form";
        }
        profService.save(prof);
        redirectAttributes.addFlashAttribute("success",
                prof.getId() == null ? "Professeur ajoute avec succes !" : "Professeur mis a jour !");
        return "redirect:/profs";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        profService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Professeur supprime !");
        return "redirect:/profs";
    }
}
