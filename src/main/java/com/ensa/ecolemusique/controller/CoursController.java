package com.ensa.ecolemusique.controller;

import com.ensa.ecolemusique.entity.Cours;
import com.ensa.ecolemusique.service.CoursService;
import com.ensa.ecolemusique.service.ProfService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/cours")
@RequiredArgsConstructor
public class CoursController {

    private final CoursService coursService;
    private final ProfService profService;

    private static final List<String> JOURS_SEMAINE = List.of(
            "Lundi", "Mardi", "Mercredi", "Jeudi", "Vendredi", "Samedi", "Dimanche"
    );

    private static final List<String> NIVEAUX = List.of(
            "Debutant", "Intermediaire", "Avance", "Expert"
    );

    @GetMapping
    public String list(@RequestParam(required = false) String niveau,
                       @RequestParam(required = false) String jour,
                       Model model) {
        model.addAttribute("coursList", coursService.filtrer(niveau, jour));
        model.addAttribute("niveaux", NIVEAUX);
        model.addAttribute("jours", JOURS_SEMAINE);
        model.addAttribute("niveauSelectionne", niveau);
        model.addAttribute("jourSelectionne", jour);
        return "cours/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("profs", profService.findAll());
        model.addAttribute("jours", JOURS_SEMAINE);
        model.addAttribute("niveaux", NIVEAUX);
        return "cours/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("cours", coursService.findById(id));
        model.addAttribute("profs", profService.findAll());
        model.addAttribute("jours", JOURS_SEMAINE);
        model.addAttribute("niveaux", NIVEAUX);
        return "cours/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Cours cours,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("profs", profService.findAll());
            model.addAttribute("jours", JOURS_SEMAINE);
            model.addAttribute("niveaux", NIVEAUX);
            return "cours/form";
        }
        coursService.save(cours);
        redirectAttributes.addFlashAttribute("success",
                cours.getId() == null ? "Cours planifie avec succes !" : "Cours mis a jour !");
        return "redirect:/cours";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        coursService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Cours supprime !");
        return "redirect:/cours";
    }
}
