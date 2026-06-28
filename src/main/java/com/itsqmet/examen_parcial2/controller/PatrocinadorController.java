package com.itsqmet.examen_parcial2.controller;

import com.itsqmet.examen_parcial2.entity.Patrocinador;
import com.itsqmet.examen_parcial2.repository.PatrocinadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patrocinadores")
@CrossOrigin(origins = "*")
public class PatrocinadorController {
    @Autowired private PatrocinadorRepository repo;
    @PostMapping public Patrocinador crear(@RequestBody Patrocinador p) { return repo.save(p); }
    @GetMapping public List<Patrocinador> listar() { return repo.findAll(); }
    @GetMapping("/{id}") public Patrocinador obtener(@PathVariable Long id) { return repo.findById(id).orElse(null); }
    @PutMapping("/{id}") public Patrocinador actualizar(@PathVariable Long id, @RequestBody Patrocinador p) { p.setId(id); return repo.save(p); }
    @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repo.deleteById(id); }

    @GetMapping("/buscar/monto")
    public List<Patrocinador> buscarPorMonto(@RequestParam Double min, @RequestParam Double max) {
        return repo.findByMontoAporteBetweenOrderByMontoAporteDesc(min, max);
    }
}