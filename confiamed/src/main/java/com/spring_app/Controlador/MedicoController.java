package com.spring_app.controller;

import com.spring_app.entidad.Medico;
import com.spring_app.servicio.MedicoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoServicio medicoServicio;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("medicos", medicoServicio.listar());
        return "pages/listaMedicos";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("medico", new Medico());
        return "pages/formMedico";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Medico medico) {
        medicoServicio.guardar(medico);
        return "redirect:/medicos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Medico medico = medicoServicio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado")); // ✅ aquí convertimos Optional a Medico
        model.addAttribute("medico", medico);
        return "pages/formMedico";
    }

    @GetMapping("/{id}/historias")
    public String verHistorias(@PathVariable Long id, Model model) {
        Medico medico = medicoServicio.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
        model.addAttribute("medico", medico);
        model.addAttribute("historias", medico.getHistorias());
        return "pages/listaHistorias";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        medicoServicio.eliminar(id);
        return "redirect:/medicos";
    }


}