package sumativa3back.sum3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sumativa3back.sum3.model.Rol;
import java.util.Optional;

/**
 * Repositorio para la entidad Rol.
 */
public interface RolRepository extends JpaRepository<Rol, Long> {
    
    /**
     * Busca un Rol por su nombre.
     * @param nombre 
     * @return 
     */
    Optional<Rol> findByNombre(String nombre);
}