package ec.edu.uteq.estudiantes.dto;

import jakarta.validation.constraints.*;

public record EstudianteRequest(
    @NotBlank @Pattern(regexp = "[0-9]{10}") String cedula,
    @NotBlank String nombres,
    @NotBlank String apellidos,
    @NotBlank @Email String correo,
    @NotBlank String carrera,
    @NotNull @Min(1) @Max(9) Integer semestre,
    Boolean estado
) {}
