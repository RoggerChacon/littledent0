package com.littledent0.littledent0.controller;

import com.littledent0.littledent0.model.HistoriaClinica;
import com.littledent0.littledent0.repository.HistoriaClinicaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/historia-clinica")
public class HistoriaClinicaController {

    private final HistoriaClinicaRepository repo;

    public HistoriaClinicaController(HistoriaClinicaRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/buscar")
public String buscar(@RequestParam(required = false) String dni, Model model) {
    if (dni != null && !dni.isEmpty()) {
        model.addAttribute("lista", repo.findAll().stream()
            .filter(h -> h.getDni().contains(dni) 
                      || (h.getNombres() + " " + h.getApellidos()).toLowerCase().contains(dni.toLowerCase()))
            .toList());
    } else {
        model.addAttribute("lista", repo.findAll());
    }
    return "historia/lista";
}
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", repo.findAll());
        return "historia/lista";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("historia", new HistoriaClinica());
        return "historia/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute HistoriaClinica historia) {
        repo.save(historia);
        return "redirect:/historia-clinica";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("historia", repo.findById(id).orElse(null));
        return "historia/form";
    }





    
    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model) {
        model.addAttribute("historia", repo.findById(id).orElse(null));
        return "historia/ver";
    }
}
