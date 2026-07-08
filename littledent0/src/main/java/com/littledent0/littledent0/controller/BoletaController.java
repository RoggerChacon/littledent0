package com.littledent0.littledent0.controller;

import com.littledent0.littledent0.model.Boleta;
import com.littledent0.littledent0.repository.BoletaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/boletas")
public class BoletaController {

    @Autowired
    private BoletaRepository boletaRepository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", boletaRepository.findAll());
        return "boletas/boletas";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("boleta", new Boleta());
        return "boletas/form";
    }

    @PostMapping("/guardar")
    public String guardar(Boleta boleta) {
        boletaRepository.save(boleta);
        return "redirect:/boletas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("boleta", boletaRepository.findById(id).get());
        return "boletas/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        boletaRepository.deleteById(id);
        return "redirect:/boletas";
    }

    @GetMapping("/imprimir/{id}")
    public String imprimir(@PathVariable Long id, Model model) {
        model.addAttribute("boleta", boletaRepository.findById(id).get());
        return "boletas/imprimir";
    }
}
