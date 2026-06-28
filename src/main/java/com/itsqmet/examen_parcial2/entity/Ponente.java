package com.itsqmet.examen_parcial2.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ponentes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ponente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "La especialidad es obligatoria")
    @Column(nullable = false)
    private String especialidad;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Debe ser un formato de correo electrónico válido")
    @Column(nullable = false)
    private String email;

    @NotNull(message = "Los años de experiencia son obligatorios")
    @Min(value = 0, message = "Los años de experiencia deben ser mayor o igual a 0")
    @Column(nullable = false)
    private Integer aniosExperiencia;
}