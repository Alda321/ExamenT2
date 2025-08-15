package edu.pe.cibertec.spring_mvc_demo.api;

import edu.pe.cibertec.spring_mvc_demo.entity.Artista;
import edu.pe.cibertec.spring_mvc_demo.respository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/artistas")
public class ArtistaController {

    @Autowired
    private ArtistaRepository artistaRepo;

    // Listar todos los artistas
    @GetMapping
    public List<Artista> listarArtistas() {
        return artistaRepo.findAll();
    }

    // Obtener artista por ID
    @GetMapping("/{id}")
    public ResponseEntity<Artista> obtenerArtista(@PathVariable Integer id) {
        Optional<Artista> artista = artistaRepo.findById(id);
        if(artista.isPresent()) {
            return ResponseEntity.ok(artista.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Crear un nuevo artista
    @PostMapping
    public Artista crearArtista(@RequestBody Artista artista) {
        return artistaRepo.save(artista);
    }


    // Actualizar artista
    @PutMapping("/{id}")
    public ResponseEntity<Artista> actualizarArtista(@PathVariable Integer id,
                                                     @RequestBody Artista artistaDetalles) {
        Optional<Artista> optionalArtista = artistaRepo.findById(id);
        if(!optionalArtista.isPresent()) return ResponseEntity.notFound().build();

        Artista artista = optionalArtista.get();
        artista.setNombreArtista(artistaDetalles.getNombreArtista());
        artista.setPaisOrigen(artistaDetalles.getPaisOrigen());
        artista.setGeneroMusical(artistaDetalles.getGeneroMusical());
        artista.setFechaDebut(artistaDetalles.getFechaDebut());

        Artista actualizado = artistaRepo.save(artista);
        return ResponseEntity.ok(actualizado);
    }


    // Eliminar artista
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarArtista(@PathVariable Integer id) {
        if(!artistaRepo.existsById(id)) return ResponseEntity.notFound().build();
        artistaRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
