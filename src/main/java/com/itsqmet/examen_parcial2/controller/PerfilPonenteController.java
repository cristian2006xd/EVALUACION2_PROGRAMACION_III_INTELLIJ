package com.itsqmet.examen_parcial2.controller;

import com.itsqmet.examen_parcial2.entity.PerfilPonente;
import com.itsqmet.examen_parcial2.repository.PerfilPonenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/perfiles")
@CrossOrigin(origins = "*")
public class PerfilPonenteController {
    @Autowired private PerfilPonenteRepository repo;
    @PostMapping public PerfilPonente crear(@RequestBody PerfilPonente p) { return repo.save(p); }
    @GetMapping public List<PerfilPonente> listar() { return repo.findAll(); }
    @GetMapping("/{id}") public PerfilPonente obtener(@PathVariable Long id) { return repo.findById(id).orElse(null); }
    @PutMapping("/{id}") public PerfilPonente actualizar(@PathVariable Long id, @RequestBody PerfilPonente p) { p.setId(id); return repo.save(p); }
    @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repo.deleteById(id); }
}