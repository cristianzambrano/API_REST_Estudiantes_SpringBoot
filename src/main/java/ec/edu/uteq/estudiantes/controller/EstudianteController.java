package ec.edu.uteq.estudiantes.controller;

import ec.edu.uteq.estudiantes.dto.*;
import ec.edu.uteq.estudiantes.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {
    private final EstudianteService service;
    public EstudianteController(EstudianteService service) {
        this.service = service;
    }

    @GetMapping
    public List<EstudianteDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public EstudianteDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<EstudianteDTO> crear(
            @Valid @RequestBody EstudianteRequest req) {
        EstudianteDTO e = service.crear(req);
        return ResponseEntity.created(
            URI.create("/api/estudiantes/" + e.id())).body(e);
    }

    @PutMapping("/{id}")
    public EstudianteDTO actualizar(@PathVariable Long id,
            @Valid @RequestBody EstudianteRequest req) {
        return service.actualizar(id, req);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/carrera/{carrera}")
    public List<EstudianteDTO> carrera(@PathVariable String carrera) {
        return service.porCarrera(carrera);
    }

    @GetMapping("/activos")
    public List<EstudianteDTO> activos() { return service.activos(); }

    @GetMapping("/total")
    public long total() { return service.total(); }
}
