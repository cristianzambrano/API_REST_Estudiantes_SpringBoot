package ec.edu.uteq.estudiantes.error;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestControllerAdvice
public class ManejadorExcepciones {
    @ExceptionHandler(EstudianteNoEncontradoException.class)
    public ResponseEntity<Map<String,String>> noEncontrado(
            EstudianteNoEncontradoException ex) {
        return ResponseEntity.status(404)
            .body(Map.of("mensaje", ex.getMessage()));
    }
    @ExceptionHandler({CedulaDuplicadaException.class,
                       DataIntegrityViolationException.class})
    public ResponseEntity<Map<String,String>> conflicto() {
        return ResponseEntity.status(409)
            .body(Map.of("mensaje", "Conflicto de datos"));
    }
}
