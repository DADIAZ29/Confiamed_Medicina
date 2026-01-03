package com.spring_app.controller;

import com.spring_app.entidad.HistoriaClinica;
import com.spring_app.servicio.HistoriaClinicaServicio;
import com.spring_app.servicio.AfiliadoServicio;
import com.spring_app.servicio.MedicoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/historias")
public class HistoriaClinicaController {

    @Autowired
    private HistoriaClinicaServicio historiaServicio;
    @Autowired
    private AfiliadoServicio afiliadoServicio;
    @Autowired
    private MedicoServicio medicoServicio;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("historias", historiaServicio.listar());
        return "pages/listaHistorias";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("historia", new HistoriaClinica());
        model.addAttribute("afiliados", afiliadoServicio.listar());
        model.addAttribute("medicos", medicoServicio.listar());
        return "pages/formHistoria";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute HistoriaClinica historia) {
        historiaServicio.guardar(historia);
        return "redirect:/historias";
    }


}