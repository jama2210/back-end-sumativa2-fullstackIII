package sumativa3back.sum3.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sumativa3back.sum3.dto.LoginDTO;
import sumativa3back.sum3.dto.UsuarioDTO;
import sumativa3back.sum3.model.Rol;
import sumativa3back.sum3.model.Usuario;
import sumativa3back.sum3.repository.RolRepository;
import sumativa3back.sum3.repository.UsuarioRepository;
import java.util.List;
import java.util.Optional;


@Service
public class UsuarioServices { // Nombre de clase corregido

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    /**
     * Verifica si un email ya está registrado en la base de datos.
     * @param email Email a verificar.
     * @return true si existe.
     */
    public boolean existsByEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    // --- Inicialización de Datos (Opcional pero útil para pruebas) ---
    
    @Transactional
    public void createDefaultRolesIfNotExist() {
        if (rolRepository.findByNombre("Administrador").isEmpty()) {
            rolRepository.save(new Rol(null, "Administrador", "Gestión total del sistema."));
        }
        if (rolRepository.findByNombre("Paciente").isEmpty()) {
            rolRepository.save(new Rol(null, "Paciente", "Consulta sus resultados de análisis."));
        }
        if (rolRepository.findByNombre("Técnico").isEmpty()) {
            rolRepository.save(new Rol(null, "Técnico", "Registra resultados de análisis."));
        }
        System.out.println("Roles por defecto creados: Administrador, Paciente, Técnico.");
    }

    //Funcionalidades de Usuarios (CRUD)

    @Transactional
    public Optional<Usuario> registerUser(UsuarioDTO usuarioDTO) {
        
        // 1. Buscar el Rol 
        Optional<Rol> rolOpt = rolRepository.findByNombre(usuarioDTO.getNombreRol());
        if (rolOpt.isEmpty()) {
            return Optional.empty(); 
        }
        
        // 2. Crear la entidad Usuario
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombreCompleto(usuarioDTO.getNombreCompleto());
        nuevoUsuario.setEmail(usuarioDTO.getEmail());
        nuevoUsuario.setContrasena(usuarioDTO.getContrasena());
        nuevoUsuario.setRol(rolOpt.get());
        
        return Optional.of(usuarioRepository.save(nuevoUsuario));
    }
    
    /**
     * @param loginDTO 
     * @return 
     */
    public Optional<Usuario> login(LoginDTO loginDTO) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(loginDTO.getEmail());

        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            // if (passwordEncoder.matches(loginDTO.getContrasena(), usuario.getContrasena()))
            if (usuario.getContrasena().equals(loginDTO.getContrasena())) {
                return Optional.of(usuario);
            }
        }
        return Optional.empty(); 
    }
    
    
    public Optional<Usuario> getUserById(Long id) {
        return usuarioRepository.findById(id);
    }
    
    
    @Transactional
    public Optional<Usuario> updateProfile(Long id, UsuarioDTO updateDTO) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);

        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            
            if (updateDTO.getNombreCompleto() != null) {
                usuario.setNombreCompleto(updateDTO.getNombreCompleto());
            }
            if (updateDTO.getContrasena() != null && !updateDTO.getContrasena().isEmpty()) {
                usuario.setContrasena(updateDTO.getContrasena());
            }
            
            return Optional.of(usuarioRepository.save(usuario));
        }
        return Optional.empty();
    }
    
    
    public boolean deleteUser(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public List<Usuario> getAllUsers() {
        return usuarioRepository.findAll();
    }
}
