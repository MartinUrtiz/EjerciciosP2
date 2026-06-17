package jdbc.ejercicio5_mvc;

public class Empleado {
    private int id;
    private String nombre;
    private String departamento;

    public Empleado() {
    }

    public Empleado(int id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
    }

    public Empleado(String nombre, String departamento) {
        this(0, nombre, departamento);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + departamento + ")";
    }
}
