package sumativa3back.sum3.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class UsuarioDTO {

    // Validaciones para el registro
    @NotBlank(message = "El nombre completo es obligatorio.")
    private String nombreCompleto;

    @NotBlank(message = "El email es obligatorio.")
    @Email(message = "Formato de email inválido.")
    private String email;

    @NotBlank(message = "El rol es obligatorio.")
    private String nombreRol;
    
    // --- Validaciones de Seguridad de Contraseña (Requisito de la pauta)
    @NotBlank(message = "La contraseña es obligatoria.")
    @Size(min = 8, message = "1. La contraseña debe tener al menos 8 caracteres.")
    @Size(max = 20, message = "2. La contraseña no debe exceder los 20 caracteres.")
    // 3 y 4 Uso de caracteres especiales, letras (mayúsculas/minúsculas) y números
    @jakarta.validation.constraints.Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()]).+$",
        message = "3 y 4. La contraseña debe contener mayúsculas, minúsculas, números y al menos un carácter especial (!@#$%^&*())."
    )
    private String contrasena;
}