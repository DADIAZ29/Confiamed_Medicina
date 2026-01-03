package com.spring_app.repositorio;

import com.spring_app.entidad.HistoriaClinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoriaClinicaRepositorio extends JpaRepository<HistoriaClinica, Long> {
    List<HistoriaClinica> findByAfiliadoCedula(String cedula);
    List<HistoriaClinica> findByMedicoId(Long medicoId);
}