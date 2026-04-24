package cl.usm.Devtools_Cer1.entities;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

@Document(collection = "libros")
public class Libro {
    @Id
    private String id;

    @NotBlank(message = "El titulo es obligatorio")
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    private String autor;

    @NotBlank(message = "El ISBN es obligatorio")
    @Size(min = 13, max = 13, message = "El ISBN debe ser de exactamente 13 caracteres")
    private String isbn;

    @NotNull(message = "El umero de paginas es obligatorio")
    @Min(value = 11, message = "El libro debe tener mas de 10 paginas")
    private Integer paginas;

    @NotBlank(message = "La categoria es obligatoria")
    private String categoria;

}
