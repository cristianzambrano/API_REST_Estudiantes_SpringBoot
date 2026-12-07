package ec.edu.uteq.estudiantes.repository;

import ec.edu.uteq.estudiantes.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    boolean existsByCedula(String cedula);
    boolean existsByCedulaAndIdNot(String cedula, Long id);
    List<Estudiante> findByCarreraIgnoreCase(String carrera);
    List<Estudiante> findByEstadoTrue();
}
