package com.itsqmet.examen_parcial2.controller;

import com.itsqmet.examen_parcial2.entity.Ponente;
import com.itsqmet.examen_parcial2.repository.PonenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ponentes")
@CrossOrigin(origins = "*")
public class PonenteController {

    @Autowired
    private PonenteRepository repository;

    @PostMapping
    public Ponente crear(@RequestBody Ponente ponente) { return repository.save(ponente); }

    @GetMapping
    public List<Ponente> listar() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Ponente obtenerPorId(@PathVariable Long id) { return repository.findById(id).orElse(null); }

    @PutMapping("/{id}")
    public Ponente actualizar(@PathVariable Long id, @RequestBody Ponente ponente) {
        ponente.setId(id);
        return repository.save(ponente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) { repository.deleteById(id); }

    @GetMapping("/buscar/especialidad")
    public List<Ponente> buscarPorEspecialidad(@RequestParam String keyword) { return repository.findByEspecialidadContainingIgnoreCase(keyword); }
}