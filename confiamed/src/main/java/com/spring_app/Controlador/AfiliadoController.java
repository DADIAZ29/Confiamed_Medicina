package com.spring_app.controller;

import com.spring_app.entidad.Afiliado;
import com.spring_app.servicio.AfiliadoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/afiliados")
public class AfiliadoController {

    @Autowired
    private AfiliadoServicio afiliadoServicio;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("afiliados", afiliadoServicio.listar());
        return "pages/listaAfiliados";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("afiliado", new Afiliado());
        return "pages/formAfiliado";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Afiliado afiliado) {
        afiliadoServicio.guardar(afiliado);
        return "redirect:/afiliados";
    }

    @GetMapping("/editar/{cedula}")
    public String editar(@PathVariable String cedula, Model model) {
        Afiliado afiliado = afiliadoServicio.buscarPorCedula(cedula)
                .orElseThrow(() -> new RuntimeException("Afiliado no encontrado"));
        model.addAttribute("afiliado", afiliado);
        return "pages/formAfiliado";
    }


    @GetMapping("/eliminar/{cedula}")
    public String eliminar(@PathVariable String cedula) {
        afiliadoServicio.eliminar(cedula);
        return "redirect:/afiliados";
    }
}