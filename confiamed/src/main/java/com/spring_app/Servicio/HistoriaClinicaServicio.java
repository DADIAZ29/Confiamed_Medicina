package com.spring_app.servicio;

import com.spring_app.entidad.HistoriaClinica;
import com.spring_app.repositorio.HistoriaClinicaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoriaClinicaServicio {

    @Autowired
    private HistoriaClinicaRepositorio repo;

    public List<HistoriaClinica> listar() {
        return repo.findAll(); }

    public HistoriaClinica guardar(HistoriaClinica historia) {
        return repo.save(historia); }

    public List<HistoriaClinica> buscarPorAfiliado(String cedula) {
        return repo.findByAfiliadoCedula(cedula); }

    public List<HistoriaClinica> buscarPorMedico(Long id) {
        return repo.findByMedicoId(id); }
}