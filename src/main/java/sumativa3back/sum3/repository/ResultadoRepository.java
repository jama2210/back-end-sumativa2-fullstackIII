package sumativa3back.sum3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sumativa3back.sum3.model.ResultadoAnalisis;
import java.util.List;

/**
 * Repositorio para la entidad ResultadoAnalisis.
 */
public interface ResultadoRepository extends JpaRepository<ResultadoAnalisis, Long> {
    
    /**
    * @param idUsuario ID del usuario (paciente).
     * @return Lista de resultados.
     */
    List<ResultadoAnalisis> findAllByIdUsuario(Long idUsuario);
}