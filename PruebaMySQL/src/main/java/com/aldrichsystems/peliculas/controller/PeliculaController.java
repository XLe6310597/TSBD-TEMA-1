package com.aldrichsystems.peliculas.controller;

import com.aldrichsystems.peliculas.entidad.Pelicula;
import com.aldrichsystems.peliculas.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaRepository peliculaRepository;

    @GetMapping
    public List<Pelicula> getAllPeliculas() {
        return peliculaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Pelicula getPeliculaById(@PathVariable Long id) {
        return peliculaRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Pelicula createPelicula(@RequestBody Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    @PutMapping("/{id}")
    public Pelicula updatePelicula(@PathVariable Long id, @RequestBody Pelicula peliculaDetails) {
        return peliculaRepository.findById(id).map(p -> {
            p.setTitulo(peliculaDetails.getTitulo());
            p.setDirector(peliculaDetails.getDirector());
            p.setAnio(peliculaDetails.getAnio());
            return peliculaRepository.save(p);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deletePelicula(@PathVariable Long id) {
        peliculaRepository.deleteById(id);
        return "Película eliminada con id: " + id;
    }
}
