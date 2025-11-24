package sumativa3back.sum3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sumativa3back.sum3.model.Laboratorio;

/**
 * Repositorio para la entidad Laboratorio.
 */
public interface LaboratorioRepository extends JpaRepository<Laboratorio, Long> {
    
}
