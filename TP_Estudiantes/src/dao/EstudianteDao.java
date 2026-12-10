
package dao;

import modelo.Estudiante;
import java.util.List;

public interface EstudianteDao {

    void Crear(Estudiante e);

    void Actualizar(Estudiante e);

    void Eliminar(int id);

    Estudiante ListarPorId(int id);

    List<Estudiante> ListarTodo();

}