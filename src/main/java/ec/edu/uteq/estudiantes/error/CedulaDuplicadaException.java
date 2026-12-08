package ec.edu.uteq.estudiantes.error;

public class CedulaDuplicadaException extends RuntimeException {
    public CedulaDuplicadaException() { super("Cédula duplicada"); }
}
