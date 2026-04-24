package cl.usm.Devtools_Cer1.repositories;

import cl.usm.Devtools_Cer1.entities.Libro;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LibroRepository extends MongoRepository<Libro,String> {

    // Metodo para buscar coincidencias parciales ignorando mayusculas y minusculas
    List<Libro> findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(String titulo, String autor);

    // Metodo que busca por autor con coincidencia exacta
    List<Libro> findByAutor(String autor);
}
