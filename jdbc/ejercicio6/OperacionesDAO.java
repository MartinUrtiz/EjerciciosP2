package jdbc.ejercicio6;

import java.util.List;

public interface OperacionesDAO {
    boolean modificar(Empleado empleado);

    boolean eliminar(int id);

    List<Empleado> consultarTodos();
}
