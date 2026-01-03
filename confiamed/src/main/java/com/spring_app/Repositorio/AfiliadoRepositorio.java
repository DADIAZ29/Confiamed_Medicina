package com.spring_app.repositorio;

import com.spring_app.entidad.Afiliado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AfiliadoRepositorio extends JpaRepository<Afiliado, String> {
    Optional<Afiliado> findByCedula(String cedula);
    boolean existsByCedula(String cedula);
}