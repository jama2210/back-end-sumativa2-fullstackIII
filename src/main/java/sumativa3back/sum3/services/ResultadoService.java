package sumativa3back.sum3.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sumativa3back.sum3.model.ResultadoAnalisis;
import sumativa3back.sum3.repository.ResultadoRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Servicio para la gestión de resultados de análisis.
 * Funcionalidades: Almacenamiento y Consulta.
 */
@Service
public class ResultadoService {

    @Autowired
    private ResultadoRepository resultadoRepository;
    
    //Funcionalidades de Resultados (CRUD)

    /**
     * Registra un nuevo resultado de análisis.
     * @param resultado 
     * @return 
     */
    @Transactional
    public ResultadoAnalisis saveResultado(ResultadoAnalisis resultado) {
        if (resultado.getFechaEmision() == null) {
            resultado.setFechaEmision(LocalDateTime.now());
        }
        return resultadoRepository.save(resultado);
    }
    
    /**
     * Consulta todos los resultados.
     * @return Lista de todos los resultados.
     */
    public List<ResultadoAnalisis> findAllResultados() {
        return resultadoRepository.findAll();
    }

    /**
     * Consulta resultados por ID de usuario.
     * @param idUsuario ID del paciente.
     * @return Lista de resultados del paciente.
     */
    public List<ResultadoAnalisis> findResultadosByUsuario(Long idUsuario) {
        return resultadoRepository.findAllByIdUsuario(idUsuario);
    }

    /**
     * Consulta un resultado por su ID.
     * @param idResultado ID del resultado.
     * @return Optional<ResultadoAnalisis>.
     */
    public Optional<ResultadoAnalisis> findResultadoById(Long idResultado) {
        return resultadoRepository.findById(idResultado);
    }
    
    /**
     * Elimina un resultado.
     */
    public boolean deleteResultado(Long id) {
        if (resultadoRepository.existsById(id)) {
            resultadoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    //Inicialización de Datos
    @Transactional
    public void createDefaultResults() {
        if (resultadoRepository.count() == 0) {
            // Asumiendo: idUsuario=98765, idLaboratorio=101, idAnalisis=1 (simulación de FKs)
            ResultadoAnalisis res1 = new ResultadoAnalisis(null, 98765L, 101L, 1L, LocalDateTime.now().minusDays(5), "4.8 x 10^6 / mm³", "Normal", "/documents/user_98765/res_5001.pdf");
            ResultadoAnalisis res2 = new ResultadoAnalisis(null, 98765L, 102L, 2L, LocalDateTime.now().minusDays(2), "Resultado en proceso", "Pendiente", null);
            ResultadoAnalisis res3 = new ResultadoAnalisis(null, 10001L, 101L, 3L, LocalDateTime.now().minusDays(1), "Detectado (120 ng/ml)", "Anormal", "/documents/user_10001/res_5003.pdf");
            
            resultadoRepository.save(res1);
            resultadoRepository.save(res2);
            resultadoRepository.save(res3);
        }
    }
}