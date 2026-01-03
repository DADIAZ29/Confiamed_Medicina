package com.spring_app.servicio;

import com.spring_app.entidad.Afiliado;
import com.spring_app.repositorio.AfiliadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AfiliadoServicio {

    @Autowired
    private AfiliadoRepositorio repo;

    public List<Afiliado> listar() {
        return repo.findAll();
    }

    public Optional<Afiliado> buscarPorCedula(String cedula) {
        return repo.findByCedula(cedula);
    }

    public Afiliado guardar(Afiliado afiliado) {
        return repo.save(afiliado);
    }

    public Afiliado actualizar(String cedula, Afiliado datos) {
        Afiliado existente = buscarPorCedula(cedula)
                .orElseThrow(() -> new RuntimeException("Afiliado no existe"));

        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setEmail(datos.getEmail());
        existente.setNumero(datos.getNumero());
        existente.setDireccion(datos.getDireccion());

        return repo.save(existente);
    }

    public void eliminar(String cedula) {
        Afiliado afiliado = buscarPorCedula(cedula)
                .orElseThrow(() -> new RuntimeException("Afiliado no existe"));
        repo.delete(afiliado);
    }
}