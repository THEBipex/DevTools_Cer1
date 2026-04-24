package cl.usm.Devtools_Cer1.controllers;

import cl.usm.Devtools_Cer1.entities.Libro;
import cl.usm.Devtools_Cer1.services.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Repository
public class LibroController {

    @Autowired
    private LibroService libroService;

    // Endpoint de /libros o /libros?search=texto [cite: 21, 23]
    @GetMapping("/libros")
    public ResponseEntity<List<Libro>> listarLibros(@RequestParam(required = false) String search) {
        List<Libro> libros = libroService.obtenerLibros(search);
        return new ResponseEntity<>(libros, HttpStatus.OK);
    }

    // Endpoint de /crearLibro [cite: 32]
    @PostMapping("/crearLibro")
    public ResponseEntity<Libro> crearLibro(@Valid @RequestBody Libro libro) {
        Libro nuevoLibro = libroService.guardarLibro(libro);
        return new ResponseEntity<>(nuevoLibro, HttpStatus.CREATED);
    }

    // Endpoint de /libros/:autor [cite:34]
    @GetMapping("libros/{autor}")
    public ResponseEntity<List<Libro>> listarPorAutor(@PathVariable String autor) {
        List<Libro> libros = libroService.obtenerLibrobyAutor(autor);
        return new ResponseEntity<>(libros, HttpStatus.OK);
    }

}
