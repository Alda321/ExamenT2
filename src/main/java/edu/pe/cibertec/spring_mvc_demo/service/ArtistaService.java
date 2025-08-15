package edu.pe.cibertec.spring_mvc_demo.service;

import edu.pe.cibertec.spring_mvc_demo.entity.Artista;
import edu.pe.cibertec.spring_mvc_demo.respository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
@Service
public class ArtistaService {
    @Autowired
    private ArtistaRepository artistaRepo;

    public List<Artista> listarArtistas() {
        return artistaRepo.findAll();
    }

    public Optional<Artista> obtenerArtista(Integer id) {
        return artistaRepo.findById(id);
    }

    public Artista crearArtista(Artista artista) {
        if (artistaRepo.existsByNombreArtistaIgnoreCase(artista.getNombreArtista())) {
            throw new RuntimeException("Artista duplicado");
        }
        return artistaRepo.save(artista);
    }

    public Artista actualizarArtista(Integer id, Artista artista) {
        Artista existente = artistaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Artista no encontrado"));
        existente.setNombreArtista(artista.getNombreArtista());
        existente.setPaisOrigen(artista.getPaisOrigen());
        existente.setGeneroMusical(artista.getGeneroMusical());
        existente.setFechaDebut(artista.getFechaDebut());
        return artistaRepo.save(existente);
    }

    public void eliminarArtista(Integer id) {
        if (!artistaRepo.existsById(id)) throw new RuntimeException("Artista no encontrado");
        artistaRepo.deleteById(id);
    }
}
