package cl.usm.Devtools_Cer1.repositories;

import cl.usm.Devtools_Cer1.entities.Libro;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface LibroRepository extends MongoRepository<Libro,String> {

    // Metodo para buscar coincidencias parciales ignorando mayusculas y minusculas
    List<Libro> findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(String titulo, String autor);

    // Metodo que busca por autor con coincidencia exacta
    List<Libro> findByAutor(String autor);
}
