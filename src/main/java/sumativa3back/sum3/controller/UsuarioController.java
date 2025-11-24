package sumativa3back.sum3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sumativa3back.sum3.dto.LoginDTO;
import sumativa3back.sum3.dto.UsuarioDTO;
import sumativa3back.sum3.model.Usuario;
import sumativa3back.sum3.services.UsuarioServices;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200") // Permite la comunicación con Angular
public class UsuarioController {

    @Autowired
    private UsuarioServices usuarioService;

    // Endpoint de prueba: Inicializa los roles si no existen
    @PostMapping("/init-roles")
    public ResponseEntity<String> initializeRoles() {
        usuarioService.createDefaultRolesIfNotExist();
        return ResponseEntity.ok("Roles inicializados con éxito.");
    }
    
    /**
     * Endpoint: /api/auth/register (Registro de usuarios)
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody UsuarioDTO usuarioDTO) {
        
        if (usuarioService.existsByEmail(usuarioDTO.getEmail())) {
            return new ResponseEntity<>("El email ya se encuentra registrado.", HttpStatus.CONFLICT);
        }

        Optional<Usuario> nuevoUsuario = usuarioService.registerUser(usuarioDTO);
        
        if (nuevoUsuario.isPresent()) {
            return new ResponseEntity<>(nuevoUsuario.get(), HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Error al registrar el usuario. El rol proporcionado no es válido.", HttpStatus.BAD_REQUEST);
        }
    }
    
    /**
     * Endpoint: /api/auth/login (Inicio de sesión)
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDTO loginDTO) {
        Optional<Usuario> usuario = usuarioService.login(loginDTO);
        
        if (usuario.isPresent()) {
            return new ResponseEntity<>(usuario.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Credenciales inválidas.", HttpStatus.UNAUTHORIZED);
        }
    }
    
    /**
     * Endpoint: /api/auth/users/{id} (Modificación de perfil)
     */
    @PutMapping("/users/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody UsuarioDTO updateDTO) {
        Optional<Usuario> updatedUser = usuarioService.updateProfile(id, updateDTO);

        if (updatedUser.isPresent()) {
            return new ResponseEntity<>(updatedUser.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Usuario no encontrado para modificar.", HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Endpoint: /api/auth/users/{id} (Eliminar usuario)
     */
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (usuarioService.deleteUser(id)) {
            return new ResponseEntity<>("Usuario eliminado correctamente.", HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>("Usuario no encontrado.", HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Endpoint: /api/auth/users (Obtener todos los usuarios - CRUD)
     */
    @GetMapping("/users")
    public ResponseEntity<List<Usuario>> getAllUsers() {
        return new ResponseEntity<>(usuarioService.getAllUsers(), HttpStatus.OK);
    }
}