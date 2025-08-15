package edu.pe.cibertec.spring_mvc_demo.respository;

import edu.pe.cibertec.spring_mvc_demo.entity.Artista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArtistaRepository extends JpaRepository<Artista, Integer> {

    // Verificar si existe un artista por nombre
    boolean existsByNombreArtistaIgnoreCase(String nombre);

    // Top artistas por total de reproducciones
    @Query("SELECT a FROM Artista a JOIN a.canciones c " +
            "GROUP BY a " +
            "ORDER BY SUM(c.numeroReproducciones) DESC")
    List<Artista> findTopArtistasPorReproducciones(); // opcionalmente, puedes limitar con Pageable

    // Artista con más canciones (si tienes relación canciones en Artista)
    @Query("SELECT a FROM Artista a JOIN a.canciones c " +
            "GROUP BY a " +
            "ORDER BY COUNT(c) DESC")
    Artista findTopByCanciones(); // reemplaza findTopByOrderByCancionesDesc
}
