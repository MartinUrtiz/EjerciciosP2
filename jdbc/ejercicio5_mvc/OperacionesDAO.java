package jdbc.ejercicio5_mvc;

import java.util.List;

public interface OperacionesDAO {
    boolean insertar(Empleado empleado);

    boolean modificar(Empleado empleado);

    boolean eliminar(int id);

    List<Empleado> consultarTodos();
}
