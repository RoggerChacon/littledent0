package com.littledent0.littledent0.controller;

import com.littledent0.littledent0.model.Receta;
import com.littledent0.littledent0.service.RecetaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/recetas")
public class RecetaController {

    private final RecetaService service;

    public RecetaController(RecetaService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(@RequestParam(value = "buscar", required = false) String buscar, Model model) {

        if (buscar != null && !buscar.isEmpty()) {
            model.addAttribute("recetas", service.buscar(buscar));
        } else {
            model.addAttribute("recetas", service.listar());
        }

        return "recetas/index";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("receta", new Receta());
        return "recetas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid Receta receta, BindingResult result) {

        if (result.hasErrors()) {
            return "recetas/form";
        }

        service.guardar(receta);
        return "redirect:/recetas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("receta", service.buscarPorId(id));
        return "recetas/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/recetas";
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model) {
        model.addAttribute("receta", service.buscarPorId(id));
        return "recetas/ver";
    }
}
