package com.facultades.gestion.controller;

import com.facultades.gestion.entity.Facultad;
import com.facultades.gestion.service.FacultadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facultades")
@CrossOrigin(origins = "*")
public class FacultadController {

    @Autowired
    private FacultadService facultadService;

    @GetMapping
    public List<Facultad> listarTodas() {
        return facultadService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Facultad> buscarPorId(@PathVariable Long id) {
        return facultadService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Facultad crear(@RequestBody Facultad facultad) {
        return facultadService.crear(facultad);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Facultad> actualizar(@PathVariable Long id, @RequestBody Facultad facultad) {
        try {
            return ResponseEntity.ok(facultadService.actualizar(id, facultad));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        facultadService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
