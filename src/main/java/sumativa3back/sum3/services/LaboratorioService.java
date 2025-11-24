package sumativa3back.sum3.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sumativa3back.sum3.model.Laboratorio;
import sumativa3back.sum3.model.TipoAnalisis;
import sumativa3back.sum3.repository.LaboratorioRepository;
import sumativa3back.sum3.repository.TipoAnalisisRepository;
import java.util.List;
import java.util.Optional;
import java.util.HashSet; 

/**
 * Servicio para la gestión de laboratorios y tipos de análisis.
 */
@Service
public class LaboratorioService {

    @Autowired
    private LaboratorioRepository laboratorioRepository;

    @Autowired
    private TipoAnalisisRepository analisisRepository;
    
    @Transactional
    public void createDefaultData() {
        // Tipos de Análisis
        if (analisisRepository.count() == 0) {
            analisisRepository.save(new TipoAnalisis(null, "Hematología Completa", "Conteo sanguíneo completo.", 25000.0));
            analisisRepository.save(new TipoAnalisis(null, "Test ADN Paternidad", "Prueba de paternidad genética.", 150000.0));
            analisisRepository.save(new TipoAnalisis(null, "Prueba de Drogas", "Screening toxicológico.", 45000.0));
            analisisRepository.save(new TipoAnalisis(null, "Perfil Bioquímico", "Glucosa, colesterol, triglicéridos, etc.", 30000.0));
        }

        // Laboratorios 
        if (laboratorioRepository.count() == 0) {
            Laboratorio lab1 = new Laboratorio(null, "Lab Clinical Central", "Av. Las Condes 1234", "+56 9 12345678", "Activo", new HashSet<>());
            Laboratorio lab2 = new Laboratorio(null, "Lab Genético Bios", "Calle Vitacura 567", "+56 9 87654321", "Activo", new HashSet<>());
            Laboratorio lab3 = new Laboratorio(null, "Lab Toxicológico Alfa", "Pza. Maipú 890", "+56 9 11223344", "Inactivo", new HashSet<>());
            
            // Asignar análisis a Lab 1
            analisisRepository.findAll().stream().forEach(lab1.getTiposAnalisis()::add);
            
            laboratorioRepository.save(lab1);
            laboratorioRepository.save(lab2);
            laboratorioRepository.save(lab3);
        }
    }
    
    //Funcionalidades de Laboratorios (CRUD)

    public List<Laboratorio> getAllLaboratories() {
        return laboratorioRepository.findAll();
    }

    public Optional<Laboratorio> getLaboratoryById(Long id) {
        return laboratorioRepository.findById(id);
    }

    @Transactional
    public Laboratorio createLaboratory(Laboratorio laboratorio) {
        return laboratorioRepository.save(laboratorio);
    }
    
    @Transactional
    public Optional<Laboratorio> updateLaboratory(Long id, Laboratorio laboratorioDetails) {
        return laboratorioRepository.findById(id).map(lab -> {
            lab.setNombre(laboratorioDetails.getNombre());
            lab.setDireccion(laboratorioDetails.getDireccion());
            lab.setTelefono(laboratorioDetails.getTelefono());
            lab.setEstado(laboratorioDetails.getEstado());
            return laboratorioRepository.save(lab);
        });
    }

    public boolean deleteLaboratory(Long id) {
        if (laboratorioRepository.existsById(id)) {
            laboratorioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    //Funcionalidad de Asignación de Análisis (Requerimiento)
    
    @Transactional
    public Optional<Laboratorio> assignAnalysisToLaboratory(Long labId, Long analisisId) {
        Optional<Laboratorio> labOpt = laboratorioRepository.findById(labId);
        Optional<TipoAnalisis> analisisOpt = analisisRepository.findById(analisisId);

        if (labOpt.isPresent() && analisisOpt.isPresent()) {
            Laboratorio lab = labOpt.get();
            TipoAnalisis analisis = analisisOpt.get();
            
            lab.getTiposAnalisis().add(analisis);
            return Optional.of(laboratorioRepository.save(lab));
        }
        return Optional.empty();
    }
    
    //Funcionalidades de Tipos de Análisis
    
    public List<TipoAnalisis> getAllTiposAnalisis() {
        return analisisRepository.findAll();
    }
}