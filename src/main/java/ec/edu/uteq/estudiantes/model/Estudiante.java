package ec.edu.uteq.estudiantes.model;

import jakarta.persistence.*;

@Entity
@Table(name = "estudiantes")
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 10)
    private String cedula;
    @Column(nullable = false)
    private String nombres;
    @Column(nullable = false)
    private String apellidos;
    @Column(nullable = false)
    private String correo;
    @Column(nullable = false)
    private String carrera;
    @Column(nullable = false)
    private Integer semestre;
    @Column(nullable = false)
    private boolean estado = true;

    public Estudiante() {}
    public Long getId() { return id; }
    public String getCedula() { return cedula; }
    public void setCedula(String v) { cedula = v; }
    public String getNombres() { return nombres; }
    public void setNombres(String v) { nombres = v; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String v) { apellidos = v; }
    public String getCorreo() { return correo; }
    public void setCorreo(String v) { correo = v; }
    public String getCarrera() { return carrera; }
    public void setCarrera(String v) { carrera = v; }
    public Integer getSemestre() { return semestre; }
    public void setSemestre(Integer v) { semestre = v; }
    public boolean isEstado() { return estado; }
    public void setEstado(boolean v) { estado = v; }
}
