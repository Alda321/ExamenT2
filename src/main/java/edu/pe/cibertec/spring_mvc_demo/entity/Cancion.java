package edu.pe.cibertec.spring_mvc_demo.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "cancion")
public class Cancion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCancion;

    @Column(nullable = false, length = 150)
    private String titulo;

    private Integer duracionSegundos;
    private LocalDate fechaLanzamiento;
    private Integer numeroReproducciones = 0;

    @ManyToOne
    @JoinColumn(name = "id_artista", nullable = false)
    private Artista artista;

    // Getters y setters

    public Integer getIdCancion() {
        return idCancion;
    }

    public void setIdCancion(Integer idCancion) {
        this.idCancion = idCancion;
    }

    public Integer getNumeroReproducciones() {
        return numeroReproducciones;
    }

    public void setNumeroReproducciones(Integer numeroReproducciones) {
        this.numeroReproducciones = numeroReproducciones;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public Integer getDuracionSegundos() {
        return duracionSegundos;
    }

    public void setDuracionSegundos(Integer duracionSegundos) {
        this.duracionSegundos = duracionSegundos;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }
}

