package sumativa3back.sum3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sumativa3back.sum3.model.Laboratorio;
import sumativa3back.sum3.model.TipoAnalisis;
import sumativa3back.sum3.services.LaboratorioService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/labs")
@CrossOrigin(origins = "http://localhost:4200")
public class LaboratorioController {

    @Autowired
    private LaboratorioService laboratorioService;

    @PostMapping("/init-data")
    public ResponseEntity<String> initializeData() {
        laboratorioService.createDefaultData();
        return ResponseEntity.ok("Datos de Laboratorios y Análisis inicializados.");
    }

    // --- CRUD de Laboratorios ---
    
    
    @GetMapping("/laboratories")
    public ResponseEntity<List<Laboratorio>> getAllLaboratories() {
        return ResponseEntity.ok(laboratorioService.getAllLaboratories());
    }

    
    @PostMapping("/laboratories")
    public ResponseEntity<Laboratorio> createLaboratory(@Valid @RequestBody Laboratorio laboratorio) {
        Laboratorio nuevoLab = laboratorioService.createLaboratory(laboratorio);
        return new ResponseEntity<>(nuevoLab, HttpStatus.CREATED);
    }
    
    
    @PutMapping("/laboratories/{id}")
    public ResponseEntity<Laboratorio> updateLaboratory(@PathVariable Long id, @Valid @RequestBody Laboratorio laboratorioDetails) {
        Optional<Laboratorio> updatedLab = laboratorioService.updateLaboratory(id, laboratorioDetails);
        return updatedLab.map(ResponseEntity::ok)
                         .orElseGet(() -> ResponseEntity.notFound().build());
    }

    
    @DeleteMapping("/laboratories/{id}")
    public ResponseEntity<Void> deleteLaboratory(@PathVariable Long id) {
        if (laboratorioService.deleteLaboratory(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // --- Gestión de Análisis ---
    
    
    @GetMapping("/analysis")
    public ResponseEntity<List<TipoAnalisis>> getAllAnalysis() {
        return ResponseEntity.ok(laboratorioService.getAllTiposAnalisis());
    }
    
    
    @PostMapping("/laboratories/{labId}/analysis/{analisisId}")
    public ResponseEntity<?> assignAnalysis(@PathVariable Long labId, @PathVariable Long analisisId) {
        Optional<Laboratorio> updatedLab = laboratorioService.assignAnalysisToLaboratory(labId, analisisId);

        if (updatedLab.isPresent()) {
            return ResponseEntity.ok(updatedLab.get());
        } else {
            return new ResponseEntity<>("Laboratorio o Análisis no encontrado.", HttpStatus.NOT_FOUND);
        }
    }
}
