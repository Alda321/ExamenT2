package edu.pe.cibertec.spring_mvc_demo.api;

import edu.pe.cibertec.spring_mvc_demo.entity.Cancion;
import edu.pe.cibertec.spring_mvc_demo.respository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    @Autowired
    private CancionRepository cancionRepo;

    // Reporte por género
    @GetMapping("/genero/{genero}")
    public ResponseEntity<Map<String, Object>> reportePorGenero(@PathVariable String genero) {
        List<Cancion> canciones = cancionRepo.findByGenero(genero);
        Integer totalReproducciones = cancionRepo.totalReproduccionesPorGenero(genero);
        if (totalReproducciones == null) {
            totalReproducciones = 0; // evita null
        }

        Map<String,Object> respuesta = new HashMap<>();
        respuesta.put("canciones", canciones);
        respuesta.put("totalReproducciones", totalReproducciones);

        return ResponseEntity.ok(respuesta);
    }

    // Canción más reproducida
    @GetMapping("/estadisticas/cancion-mas-reproducida")
    public ResponseEntity<Cancion> cancionMasReproducida() {
        Cancion c = cancionRepo.findTopByOrderByNumeroReproduccionesDesc();
        return ResponseEntity.ok(c);
    }

    // Total de reproducciones por país
    @GetMapping("/estadisticas/reproducciones-por-pais")
    public ResponseEntity<Map<String, Integer>> reproduccionesPorPais() {
        List<Object[]> raw = cancionRepo.totalReproduccionesPorPaisRaw();
        Map<String, Integer> map = new HashMap<>();
        for(Object[] row : raw) {
            map.put((String) row[0], ((Number) row[1]).intValue());
        }
        return ResponseEntity.ok(map);
    }

    // Promedio de duración por género
    @GetMapping("/estadisticas/promedio-duracion-por-genero")
    public ResponseEntity<Map<String, Double>> promedioDuracionPorGenero() {
        List<Object[]> raw = cancionRepo.promedioDuracionPorGeneroRaw();
        Map<String, Double> map = new HashMap<>();
        for(Object[] row : raw) {
            map.put((String) row[0], ((Number) row[1]).doubleValue());
        }
        return ResponseEntity.ok(map);
    }
}
