package ec.edu.uteq.estudiantes.error;

public class CedulaDuplicadaException extends RuntimeException {

    public CedulaDuplicadaException(String mensaje) {
        super(mensaje);
    }
}
