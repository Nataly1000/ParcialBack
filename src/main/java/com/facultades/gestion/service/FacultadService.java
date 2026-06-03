package com.facultades.gestion.service;

import com.facultades.gestion.entity.Facultad;
import com.facultades.gestion.repository.FacultadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FacultadService {

    @Autowired
    private FacultadRepository facultadRepository;

    public List<Facultad> listarTodas() {
        return facultadRepository.findAll();
    }

    public Optional<Facultad> buscarPorId(Long id) {
        return facultadRepository.findById(id);
    }

    public Facultad crear(Facultad facultad) {
        return facultadRepository.save(facultad);
    }

    public Facultad actualizar(Long id, Facultad facultadActualizada) {
        Facultad facultad = facultadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facultad no encontrada con id: " + id));
        facultad.setNombre(facultadActualizada.getNombre());
        facultad.setDecano(facultadActualizada.getDecano());
        facultad.setUbicacion(facultadActualizada.getUbicacion());
        return facultadRepository.save(facultad);
    }

    public void eliminar(Long id) {
        facultadRepository.deleteById(id);
    }
}
