package ec.edu.uteq.estudiantes.service;

import ec.edu.uteq.estudiantes.component.GeneradorCodigo;
import ec.edu.uteq.estudiantes.dto.*;
import ec.edu.uteq.estudiantes.error.*;
import ec.edu.uteq.estudiantes.model.Estudiante;
import ec.edu.uteq.estudiantes.repository.EstudianteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class EstudianteService {
    private final EstudianteRepository repository;
    private final GeneradorCodigo generador;

    public EstudianteService(EstudianteRepository repository,
                             GeneradorCodigo generador) {
        this.repository = repository;
        this.generador = generador;
    }

    public List<EstudianteDTO> listar() {
        return repository.findAll().stream().map(this::dto).toList();
    }
    public EstudianteDTO buscar(Long id) {
        return dto(obtener(id));
    }
    public EstudianteDTO crear(EstudianteRequest req) {
        if (repository.existsByCedula(req.cedula()))
            throw new CedulaDuplicadaException();
        Estudiante e = new Estudiante();
        copiar(e, req);
        e.setEstado(true);
        return dto(repository.save(e));
    }
    public EstudianteDTO actualizar(Long id, EstudianteRequest req) {
        Estudiante e = obtener(id);
        if (repository.existsByCedulaAndIdNot(req.cedula(), id))
            throw new CedulaDuplicadaException();
        copiar(e, req);
        if (req.estado() != null) e.setEstado(req.estado());
        return dto(repository.save(e));
    }
    public void eliminar(Long id) {
        repository.delete(obtener(id));
    }
    public List<EstudianteDTO> porCarrera(String carrera) {
        return repository.findByCarreraIgnoreCase(carrera)
            .stream().map(this::dto).toList();
    }
    public List<EstudianteDTO> activos() {
        return repository.findByEstadoTrue()
            .stream().map(this::dto).toList();
    }
    public long total() { return repository.count(); }

    private Estudiante obtener(Long id) {
        return repository.findById(id)
            .orElseThrow(EstudianteNoEncontradoException::new);
    }
    private void copiar(Estudiante e, EstudianteRequest r) {
        e.setCedula(r.cedula());
        e.setNombres(r.nombres());
        e.setApellidos(r.apellidos());
        e.setCorreo(r.correo());
        e.setCarrera(r.carrera());
        e.setSemestre(r.semestre());
    }
    private EstudianteDTO dto(Estudiante e) {
        return new EstudianteDTO(e.getId(), generador.generar(e.getId()),
            e.getCedula(), e.getNombres(), e.getApellidos(),
            e.getCorreo(), e.getCarrera(), e.getSemestre(), e.isEstado());
    }
}
