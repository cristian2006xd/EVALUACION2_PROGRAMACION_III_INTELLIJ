package com.itsqmet.examen_parcial2.repository;

import com.itsqmet.examen_parcial2.entity.PerfilPonente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerfilPonenteRepository extends JpaRepository<PerfilPonente, Long> {
}