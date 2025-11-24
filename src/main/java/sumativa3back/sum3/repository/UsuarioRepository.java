package sumativa3back.sum3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sumativa3back.sum3.model.Usuario;
import java.util.Optional;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    /**

     * @param email 
     * @return 
     */
    Optional<Usuario> findByEmail(String email);
    
    /**
     * Verifica si existe un usuario con un email dado.
     * @param email Email a verificar.
     * @return true si existe.
     */
    boolean existsByEmail(String email);
}
