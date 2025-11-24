package sumativa3back.sum3.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * DTO para el inicio de sesión.
 */
@Data
public class LoginDTO {
    
    @NotBlank(message = "El email es obligatorio.")
    @Email(message = "Formato de email inválido.")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria.")
    private String contrasena;
}
