package com.itsqmet.examen_parcial2.repository;

import com.itsqmet.examen_parcial2.entity.Patrocinador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatrocinadorRepository extends JpaRepository<Patrocinador, Long> {

    List<Patrocinador> findByMontoAporteBetweenOrderByMontoAporteDesc(Double min, Double max);

}