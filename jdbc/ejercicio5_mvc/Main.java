package jdbc.ejercicio5_mvc;

public class Main {
    public static void main(String[] args) {
        OperacionesDAO dao = new EmpleadoDAO();

        dao.insertar(new Empleado("Ana Garcia", "Recursos Humanos"));
        dao.insertar(new Empleado("Luis Perez", "Sistemas"));

        System.out.println("Listado inicial:");
        dao.consultarTodos().forEach(System.out::println);

        dao.modificar(new Empleado(1, "Ana Garcia", "Finanzas"));
        dao.eliminar(2);

        System.out.println("Listado final:");
        dao.consultarTodos().forEach(System.out::println);
    }
}
