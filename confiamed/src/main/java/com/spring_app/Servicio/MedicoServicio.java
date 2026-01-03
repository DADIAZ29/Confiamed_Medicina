package com.spring_app.servicio;

import com.spring_app.entidad.Medico;
import com.spring_app.repositorio.MedicoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoServicio {

    @Autowired
    private MedicoRepositorio repo;

    public List<Medico> listar() {
        return repo.findAll();
    }

    // Buscar médico por ID
    public Optional<Medico> buscarPorId(Long id) {
        return repo.findById(id);
    }

    public Medico guardar(Medico medico) {
        return repo.save(medico);
    }

    public Medico actualizar(Long id, Medico datos) {
        Medico existente = buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Médico no existe"));

        existente.setNombre(datos.getNombre());
        existente.setEspecialidad(datos.getEspecialidad());

        return repo.save(existente);
    }

    public void eliminar(Long id) {
        Medico medico = buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Médico no existe"));
        repo.delete(medico);
    }
}