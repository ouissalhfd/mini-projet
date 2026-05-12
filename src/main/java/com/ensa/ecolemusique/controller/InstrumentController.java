package com.ensa.ecolemusique.controller;

import com.ensa.ecolemusique.entity.Instrument;
import com.ensa.ecolemusique.service.InstrumentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/instruments")
@RequiredArgsConstructor
public class InstrumentController {

    private final InstrumentService instrumentService;

    @GetMapping
    public String list(@RequestParam(required = false) String famille,
                       @RequestParam(required = false) Boolean disponibilite,
                       Model model) {
        model.addAttribute("instruments", instrumentService.filtrer(famille, disponibilite));
        model.addAttribute("familles", instrumentService.getFamilles());
        model.addAttribute("familleSelectionnee", famille);
        model.addAttribute("disponibiliteSelectionnee", disponibilite);
        return "instruments/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("instrument", new Instrument());
        return "instruments/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("instrument", instrumentService.findById(id));
        return "instruments/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Instrument instrument,
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "instruments/form";
        }
        instrumentService.save(instrument);
        redirectAttributes.addFlashAttribute("success",
                instrument.getId() == null ? "Instrument ajoute avec succes !" : "Instrument mis a jour !");
        return "redirect:/instruments";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        instrumentService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Instrument supprime !");
        return "redirect:/instruments";
    }
}
