package edu.pe.cibertec.spring_mvc_demo.controller;

import edu.pe.cibertec.spring_mvc_demo.entity.Cancion;
import edu.pe.cibertec.spring_mvc_demo.service.CancionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/canciones")
public class CancionViewController {

    private final CancionService cancionService;

    public CancionViewController(CancionService cancionService) {
        this.cancionService = cancionService;
    }

    // Listar canciones
    @GetMapping
    public String listarCanciones(Model model) {
        model.addAttribute("canciones", cancionService.listarCanciones());
        return "canciones/lista"; // archivo en templates
    }

    // Formulario para nueva canción
    @GetMapping("/nueva")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("cancion", new Cancion());
        return "canciones/formulario";
    }

    // Guardar canción (crear)
    @PostMapping
    public String guardarCancion(@ModelAttribute Cancion cancion) {
        cancionService.crearCancion(cancion);
        return "redirect:/canciones";
    }

    // Editar canción
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("cancion", cancionService.obtenerCancion(Math.toIntExact(id)).orElseThrow());
        return "canciones/formulario";
    }

    // Eliminar canción
    @GetMapping("/eliminar/{id}")
    public String eliminarCancion(@PathVariable Long id) {
        cancionService.eliminarCancion(Math.toIntExact(id));
        return "redirect:/canciones";
    }
}
