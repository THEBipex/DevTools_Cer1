package cl.usm.Devtools_Cer1.services;

import cl.usm.Devtools_Cer1.entities.Libro;
import cl.usm.Devtools_Cer1.repositories.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    // Logica para la creacion del Libro (/crearLibro)
    public Libro guardarLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    // Logica para los libros (/libros) y la busqueda de estos (/libros?search=)
    public List<Libro> obtenerLibros(String search) {

        // Si el seach viene con texto, usamos la busqueda parcial
        if (search != null && !search.trim().isEmpty()) {
            return libroRepository.findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(search, search);
        }
        // Si no hay search, procede a devolver todo el catalogo
        return libroRepository.findAll();
    }

    // Logica para la busqueda de Libros por autor (/libros/:autor)
    public List<Libro> obtenerLibrobyAutor(String autor) {
        return libroRepository.findByAutor(autor);
    }

}
