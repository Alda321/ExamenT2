package edu.pe.cibertec.spring_mvc_demo.controller;

import edu.pe.cibertec.spring_mvc_demo.entity.Cancion;
import edu.pe.cibertec.spring_mvc_demo.entity.Artista;
import edu.pe.cibertec.spring_mvc_demo.service.CancionService;
import edu.pe.cibertec.spring_mvc_demo.service.ArtistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/canciones")
public class CancionController {
    @Autowired
    private CancionService cancionService;

    @GetMapping
    public List<Cancion> listar() { return cancionService.listarCanciones(); }

    @GetMapping("/{id}")
    public ResponseEntity<Cancion> obtener(@PathVariable Integer id) {
        return cancionService.obtenerCancion(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Cancion crear(@RequestBody Cancion cancion) { return cancionService.crearCancion(cancion); }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) { cancionService.eliminarCancion(id); }
}
