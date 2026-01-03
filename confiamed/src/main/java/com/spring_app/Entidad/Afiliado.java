package com.spring_app.entidad;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "afiliados")
public class Afiliado {

    @Id
    @Column(unique = true, nullable = false, length = 10)
    @NotBlank
    @Size(min = 10, max = 10, message = "La cédula debe tener 10 dígitos")
    private String cedula;

    @Size(min = 3, max = 50)
    private String nombre;

    @Size(min = 3, max = 50)
    private String apellido;

    @Email(message = "Correo electrónico inválido")
    @Column(unique = true)
    private String email;

    @Pattern(regexp = "(\\+593)?\\d{7,10}", message = "Teléfono inválido")
    private String numero;

    private String direccion;

    @OneToMany(mappedBy = "afiliado", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HistoriaClinica> historias = new ArrayList<>();
}