package com.littledent0.littledent0.controller;

import com.littledent0.littledent0.model.Paciente;
import com.littledent0.littledent0.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", service.listar());
        return "paciente/paciente-lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "paciente/paciente-form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("paciente") Paciente p,
                          BindingResult result) {

        if (result.hasErrors()) return "paciente/paciente-form";

        service.guardar(p);
        return "redirect:/pacientes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("paciente", service.buscarPorId(id));
        return "paciente/paciente-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "redirect:/pacientes";
    }

    @PostMapping("/buscar-dni")
    public String buscarPorDni(@RequestParam String dni, Model model) {
        model.addAttribute("resultado", service.buscarPorDni(dni));
        return "paciente/paciente-buscar";
    }

    @GetMapping("/imprimir")
    public String imprimir(Model model) {
        model.addAttribute("lista", service.listar());
        return "paciente/paciente-imprimir";
    }
}