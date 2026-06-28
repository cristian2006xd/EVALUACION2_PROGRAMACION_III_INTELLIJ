package com.itsqmet.examen_parcial2.controller;

import com.itsqmet.examen_parcial2.entity.Evento;
import com.itsqmet.examen_parcial2.repository.EventoRepository;
import com.itsqmet.examen_parcial2.service.PdfService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@CrossOrigin(origins = "*")
public class EventoController {
    @Autowired private EventoRepository repo;
    @PostMapping
    public Evento crear(@RequestBody Evento e) {
        return repo.save(e);
    }
    @GetMapping public List<Evento> listar() { return repo.findAll(); }
    @GetMapping("/{id}") public Evento obtener(@PathVariable Long id) { return repo.findById(id).orElse(null); }
    @PutMapping("/{id}") public Evento actualizar(@PathVariable Long id, @RequestBody Evento e) { e.setId(id); return repo.save(e); }
    @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { repo.deleteById(id); }

    @GetMapping("/buscar/tipo")
    public List<Evento> buscarPorTipo(@RequestParam String tipo) { return repo.findByTipoOrderByNombreAsc(tipo); }

    @GetMapping("/buscar/capacidad-ponente")
    public List<Evento> buscarPorCapacidadYPonente(@RequestParam Integer capacidad, @RequestParam Long ponenteId) {
        return repo.findByCapacidadGreaterThanEqualAndPonenteId(capacidad, ponenteId);
    }

    @GetMapping("/buscar/ponente")
    public List<Evento> buscarPorPonente(@RequestParam Long ponenteId) { return repo.findByPonenteIdOrderByFechaDesc(ponenteId); }

    @Autowired
    private PdfService pdfService;

    @GetMapping("/reporte/pdf")
    public void generarPdf(HttpServletResponse response) throws Exception {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=eventos.pdf");
        List<Evento> eventos = repo.findAll();
        pdfService.exportarEventos(eventos, response);
    }
}