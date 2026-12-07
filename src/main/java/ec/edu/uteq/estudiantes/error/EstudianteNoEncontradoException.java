package ec.edu.uteq.estudiantes.error;

public class EstudianteNoEncontradoException extends RuntimeException {

    public EstudianteNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
