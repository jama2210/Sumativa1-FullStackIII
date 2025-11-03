package laboratorio.com.laboratorio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity 

@Table(name = "usuarios_Laboratorio")
public class usuario {
    @Id
   // @NotNull(message = "El ID no puede ser nulo")
    @Positive(message = "El ID debe ser un número positivo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @NotBlank(message = "El nombre no puede estar vacío")
    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @NotBlank(message = "El nombre correo no puede estar vacio")
    @Column(name = "email")
    private String email;

    @NotBlank(message = "La contraseña no puede estar vacia")
    @Column(name = "password")
    private String password;

    @Column(name = "rol_id")
    private int rol;
    
}

