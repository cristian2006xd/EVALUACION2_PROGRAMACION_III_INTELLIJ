package com.itsqmet.examen_parcial2.repository;

import com.itsqmet.examen_parcial2.entity.Ponente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PonenteRepository extends JpaRepository<Ponente, Long> {

    List<Ponente> findByEspecialidadContainingIgnoreCase(String keyword);

}