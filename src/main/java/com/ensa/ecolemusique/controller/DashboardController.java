package com.ensa.ecolemusique.controller;

import com.ensa.ecolemusique.service.CoursService;
import com.ensa.ecolemusique.service.InstrumentService;
import com.ensa.ecolemusique.service.ProfService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final CoursService coursService;
    private final InstrumentService instrumentService;
    private final ProfService profService;

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        // KPIs principaux
        model.addAttribute("totalCours", coursService.countCoursParSemaine());
        model.addAttribute("totalInstruments", instrumentService.count());
        model.addAttribute("instrumentsDispos", instrumentService.countDisponibles());
        model.addAttribute("totalProfs", profService.count());

        // Stats detaillees
        model.addAttribute("coursParJour", coursService.coursParJour());
        model.addAttribute("popularite", instrumentService.popularitePersonFamille());

        return "dashboard";
    }
}
