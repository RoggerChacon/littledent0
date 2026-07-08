package com.littledent0.littledent0.controller;

import com.littledent0.littledent0.model.Cita;
import com.littledent0.littledent0.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/citas")
public class CitaController {

    private final CitaService service;

    public CitaController(CitaService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(@RequestParam(value = "buscar", required = false) String buscar, Model model) {

        if (buscar != null && !buscar.isEmpty()) {
            model.addAttribute("citas", service.buscar(buscar));
        } else {
            model.addAttribute("citas", service.listar());
        }

        return "citas/index";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("cita", new Cita());
        return "citas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid Cita cita, BindingResult result) {

        if (result.hasErrors()) {
            return "citas/form";
        }

        service.guardar(cita);
        return "redirect:/citas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("cita", service.buscarPorId(id));
        return "citas/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/citas";
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model) {
        model.addAttribute("cita", service.buscarPorId(id));
        return "citas/ver";
    }
}
