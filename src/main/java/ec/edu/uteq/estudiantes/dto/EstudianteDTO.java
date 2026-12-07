package ec.edu.uteq.estudiantes.dto;

public record EstudianteDTO(
    Long id,
    String codigo,
    String cedula,
    String nombres,
    String apellidos,
    String correo,
    String carrera,
    Integer semestre,
    boolean estado
) {}
