package ec.edu.uteq.estudiantes.component;

import org.springframework.stereotype.Component;

@Component
public class GeneradorCodigo {
    public String generar(Long id) {
        return String.format("EST-%04d", id);
    }
}
