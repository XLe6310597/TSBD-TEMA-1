package com.aldrichsystems.canciones.controller;

import com.aldrichsystems.canciones.entidad.Cancion;
import com.aldrichsystems.canciones.repository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/canciones")
public class CancionController {

    @Autowired
    private CancionRepository cancionRepository;

    @GetMapping
    public List<Cancion> getAllCanciones() {
        return cancionRepository.findAll();
    }

    @GetMapping("/{id}")
    public Cancion getCancionById(@PathVariable String id) {
        return cancionRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Cancion createCancion(@RequestBody Cancion cancion) {
        return cancionRepository.save(cancion);
    }

    @PutMapping("/{id}")
    public Cancion updateCancion(@PathVariable String id, @RequestBody Cancion cancionDetails) {
        return cancionRepository.findById(id).map(c -> {
            c.setTitulo(cancionDetails.getTitulo());
            c.setArtista(cancionDetails.getArtista());
            c.setAlbum(cancionDetails.getAlbum());
            c.setAnio(cancionDetails.getAnio());
            return cancionRepository.save(c);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteCancion(@PathVariable String id) {
        cancionRepository.deleteById(id);
        return "Canción eliminada con id: " + id;
    }
}
