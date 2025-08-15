package edu.pe.cibertec.spring_mvc_demo.service;

import edu.pe.cibertec.spring_mvc_demo.entity.Cancion;
import edu.pe.cibertec.spring_mvc_demo.respository.ArtistaRepository;
import edu.pe.cibertec.spring_mvc_demo.respository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
@Service
public class CancionService {
    @Autowired
    private CancionRepository cancionRepo;

    @Autowired
    private ArtistaRepository artistaRepo;

    public List<Cancion> listarCanciones() {
        return cancionRepo.findAll();
    }

    public Optional<Cancion> obtenerCancion(Integer id) {
        return cancionRepo.findById(id);
    }

    public Cancion crearCancion(Cancion cancion) {
        if (cancionRepo.existsByTituloAndArtista(cancion.getTitulo(), cancion.getArtista())) {
            throw new RuntimeException("Canción duplicada para este artista");
        }
        return cancionRepo.save(cancion);
    }

    public void eliminarCancion(Integer id) {
        if (!cancionRepo.existsById(id)) throw new RuntimeException("Canción no encontrada");
        cancionRepo.deleteById(id);
    }

    public Map<String, Integer> totalReproduccionesPorPais() {
        List<Object[]> resultados = cancionRepo.totalReproduccionesPorPaisRaw();
        Map<String, Integer> map = new HashMap<>();
        for(Object[] row : resultados) {
            map.put((String) row[0], ((Number) row[1]).intValue());
        }
        return map;
    }

    public Map<String, Double> promedioDuracionPorGenero() {
        List<Object[]> resultados = cancionRepo.promedioDuracionPorGeneroRaw();
        Map<String, Double> map = new HashMap<>();
        for(Object[] row : resultados) {
            map.put((String) row[0], ((Number) row[1]).doubleValue());
        }
        return map;
    }
}
