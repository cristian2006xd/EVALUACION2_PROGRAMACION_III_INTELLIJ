package com.itsqmet.examen_parcial2.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "perfiles_ponente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerfilPonente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 500)
    private String biografia;

    @Column(length = 255)
    private String linkedin;

    @Column(length = 255)
    private String paginaWeb;

    @OneToOne
    @JoinColumn(name = "ponente_id", nullable = false)
    @JsonIgnore
    private Ponente ponente;
}