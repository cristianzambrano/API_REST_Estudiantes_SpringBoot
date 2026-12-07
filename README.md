# UTEQ — API REST de gestión de estudiantes

Bases de la Programación Web · Unidad 2 · Temas 1 y 2.

Proyecto de laboratorio: Spring Boot 4.1.3, Java 21, Maven, Spring MVC, Spring Data JPA, Bean Validation y H2 embebida.

## Arquitectura

Cliente HTTP → DispatcherServlet → EstudianteController → EstudianteService → EstudianteRepository → H2.

El modelo JPA representa la tabla estudiantes; los DTO definen entrada y salida; GeneradorCodigo deriva EST-0001 del ID. Spring administra los componentes e inyecta sus dependencias por constructor.

## Ejecutar

Requisitos: JDK 21 y conexión a Maven Central. Desde la raíz:

```powershell
.\mvnw.cmd -U clean verify
.\mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw -U clean verify
./mvnw spring-boot:run
```

## H2 Database

- Consola local: http://localhost:8080/h2-console
- Driver: org.h2.Driver
- JDBC URL: jdbc:h2:mem:estudiantesdb;DB_CLOSE_DELAY=-1
- Usuario: sa
- Contraseña: vacía

```sql
SELECT * FROM ESTUDIANTES;
SELECT COUNT(*) FROM ESTUDIANTES;
```

Los datos se pierden al detener la JVM. La consola y las credenciales de desarrollo no son para producción.

## Endpoints

| Método | Ruta | Resultado |
|---|---|---|
| GET | /api/estudiantes | 200 |
| GET | /api/estudiantes/{id} | 200 / 404 |
| POST | /api/estudiantes | 201 / 400 / 409 |
| PUT | /api/estudiantes/{id} | 200 / 400 / 404 / 409 |
| DELETE | /api/estudiantes/{id} | 204 / 404 |
| GET | /api/estudiantes/carrera/{carrera} | 200 |
| GET | /api/estudiantes/activos | 200 |
| GET | /api/estudiantes/total | 200 |

Ejemplo POST:

```json
{
  "cedula": "1200000001",
  "nombres": "Carlos Andres",
  "apellidos": "Mendoza Vera",
  "correo": "cmendoza@example.com",
  "carrera": "Sistemas de Informacion",
  "semestre": 4
}
```

En PUT se envía el cuerpo completo; estado es opcional y se conserva si se omite. Al registrar, estado es true. El código se genera a partir del ID. Se valida la cédula de diez dígitos, los campos obligatorios, correo y semestre del 1 al 9. No se verifica el algoritmo nacional de cédula.

## Pruebas Postman

Importar [la colección](postman/GestionEstudiantes.postman_collection.json), ejecutar la aplicación y utilizar Collection Runner en el orden indicado. La primera petición guarda el ID devuelto. Las doce pruebas de la guía incluyen cinco registros iniciales (16 solicitudes en total). Reiniciar la aplicación antes de repetir la colección para comenzar con H2 vacía.

## Alcance

Práctica de desarrollo local con datos ficticios; no requiere PostgreSQL, autenticación JWT, ni Docker.
