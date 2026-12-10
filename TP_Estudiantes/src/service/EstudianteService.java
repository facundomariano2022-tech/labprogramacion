
package service;

import dao.EstudianteDao;
import dao.EstudianteDaoImpl;
import modelo.Estudiante;
import java.util.List;

public class EstudianteService {

    private EstudianteDao dao;

    public EstudianteService() {
        dao = new EstudianteDaoImpl();
    }

    public void Registrar(String nombre, String apellido, int dni, String curso) {
        Estudiante e = new Estudiante(0, nombre, apellido, dni, curso);
        dao.Crear(e);
    }

    public void Actualizar(int id, String nombre, String apellido, int dni, String curso) {
        Estudiante e = new Estudiante(id, nombre, apellido, dni, curso);
        dao.Actualizar(e);
    }

    public void Eliminar(int id) {
        dao.Eliminar(id);
    }

    public Estudiante ListarPorId(int id) {
        return dao.ListarPorId(id);
    }

    public List<Estudiante> ListarTodo() {
        return dao.ListarTodo();
    }
}