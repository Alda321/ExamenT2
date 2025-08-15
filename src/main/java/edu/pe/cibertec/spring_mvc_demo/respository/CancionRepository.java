package edu.pe.cibertec.spring_mvc_demo.respository;

import edu.pe.cibertec.spring_mvc_demo.entity.Artista;
import edu.pe.cibertec.spring_mvc_demo.entity.Cancion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CancionRepository extends JpaRepository<Cancion, Integer> {

    // Buscar canciones por género del artista
    @Query("SELECT c FROM Cancion c WHERE c.artista.generoMusical = :genero")
    List<Cancion> findByGenero(@Param("genero") String genero);

    // Total de reproducciones por género del artista
    @Query("SELECT SUM(c.numeroReproducciones) FROM Cancion c WHERE c.artista.generoMusical = :genero")
    Integer totalReproduccionesPorGenero(@Param("genero") String genero);

    // Verificar canciones duplicadas para un mismo artista
    boolean existsByTituloAndArtista(String titulo, Artista artista);

    // Total de reproducciones por país de origen del artista (raw)
    @Query("SELECT c.artista.paisOrigen AS pais, SUM(c.numeroReproducciones) AS total " +
            "FROM Cancion c GROUP BY c.artista.paisOrigen")
    List<Object[]> totalReproduccionesPorPaisRaw();

    // Promedio de duración de canciones por género del artista (raw)
    @Query("SELECT c.artista.generoMusical AS genero, AVG(c.duracionSegundos) AS promedio " +
            "FROM Cancion c GROUP BY c.artista.generoMusical")
    List<Object[]> promedioDuracionPorGeneroRaw();

    // Canción más reproducida
    Cancion findTopByOrderByNumeroReproduccionesDesc();
}
