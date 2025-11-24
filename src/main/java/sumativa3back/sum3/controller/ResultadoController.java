package sumativa3back.sum3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sumativa3back.sum3.model.ResultadoAnalisis;
import sumativa3back.sum3.services.ResultadoService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "http://localhost:4200")
public class ResultadoController {

    @Autowired
    private ResultadoService resultadoService;

    @PostMapping("/init-data")
    public ResponseEntity<String> initializeData() {
        resultadoService.createDefaultResults();
        return ResponseEntity.ok("Datos de Resultados de Análisis inicializados.");
    }

    // --- CRUD de Resultados ---

    @PostMapping("/register")
    public ResponseEntity<ResultadoAnalisis> registerResultado(@Valid @RequestBody ResultadoAnalisis resultado) {
        ResultadoAnalisis nuevoResultado = resultadoService.saveResultado(resultado);
        return new ResponseEntity<>(nuevoResultado, HttpStatus.CREATED);
    }
    
  
    @GetMapping("/{id}")
    public ResponseEntity<ResultadoAnalisis> getResultadoById(@PathVariable Long id) {
        Optional<ResultadoAnalisis> resultado = resultadoService.findResultadoById(id);
        return resultado.map(ResponseEntity::ok)
                        .orElseGet(() -> ResponseEntity.notFound().build());
    }

   
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ResultadoAnalisis>> getResultadosByUsuario(@PathVariable Long userId) {
        List<ResultadoAnalisis> resultados = resultadoService.findResultadosByUsuario(userId);
        return ResponseEntity.ok(resultados);
    }

   
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResultado(@PathVariable Long id) {
        if (resultadoService.deleteResultado(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
