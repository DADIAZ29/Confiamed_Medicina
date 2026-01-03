package com.spring_app.entidad;

import com.spring_app.entidad.Afiliado;
import com.spring_app.entidad.Medico;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "historias_clinicas")
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaApertura;

    private String notas;

    @ManyToOne
    @JoinColumn(name = "afiliado_cedula", nullable = false)
    private Afiliado afiliado;

    @ManyToOne
    @JoinColumn(name = "medico_id", nullable = false)
    private Medico medico;
}
