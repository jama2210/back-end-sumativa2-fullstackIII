package sumativa3back.sum3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sumativa3back.sum3.model.TipoAnalisis;
import java.util.Optional;

/**
 * Repositorio para la entidad TipoAnalisis.
 */
public interface TipoAnalisisRepository extends JpaRepository<TipoAnalisis, Long> {
    
    Optional<TipoAnalisis> findByNombre(String nombre);
}