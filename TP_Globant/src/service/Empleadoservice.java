
package service;

import dao.EmpleadoDao;
import dao.EmpleadoDaoImpl;
import modelo.Empleado;
import excepciones.*;
import java.sql.SQLException;
import java.util.List;

public class EmpleadoService {

    private EmpleadoDao dao;

    public EmpleadoService() {
        dao = new EmpleadoDaoImpl();
    }

    private void validarDatos(String nombre, String apellido, int dni,
                              String cargo, double salario, int id)
            throws DniInvalidoException, DniDuplicadoException,
                   SalarioInvalidoException, CargoInvalidoException,
                   SQLException {

        String dniTexto = String.valueOf(dni);

        if (dni <= 0 || dniTexto.length() < 7 || dniTexto.length() > 8) {
            throw new DniInvalidoException("El DNI debe tener 7 u 8 digitos");
        }

        Empleado encontrado = dao.BuscarPorDni(dni);

        if (encontrado != null && encontrado.getId() != id) {
            throw new DniDuplicadoException("El DNI ya esta registrado");
        }

        if (salario <= 0) {
            throw new SalarioInvalidoException("El salario debe ser mayor a cero");
        }

        if (!cargo.equalsIgnoreCase("Analista") &&
            !cargo.equalsIgnoreCase("Desarrollador") &&
            !cargo.equalsIgnoreCase("Gerente") &&
            !cargo.equalsIgnoreCase("Soporte")) {

            throw new CargoInvalidoException("El cargo no esta permitido");
        }
    }

    public void Registrar(String nombre, String apellido, int dni,
                          String cargo, double salario)
            throws DniInvalidoException, DniDuplicadoException,
                   SalarioInvalidoException, CargoInvalidoException,
                   SQLException {

        validarDatos(nombre, apellido, dni, cargo, salario, 0);

        Empleado e = new Empleado(
            0, nombre, apellido, dni, cargo, salario, true
        );

        dao.Crear(e);
    }

    public void Actualizar(int id, String nombre, String apellido,
                           int dni, String cargo, double salario)
            throws DniInvalidoException, DniDuplicadoException,
                   SalarioInvalidoException, CargoInvalidoException,
                   EmpleadoNoEncontradoException, SQLException {

        Empleado existente = dao.ListarPorId(id);

        if (existente == null) {
            throw new EmpleadoNoEncontradoException("El empleado no existe");
        }

        validarDatos(nombre, apellido, dni, cargo, salario, id);

        Empleado e = new Empleado(
            id, nombre, apellido, dni, cargo, salario, existente.isActivo()
        );

        dao.Actualizar(e);
    }

    public void Eliminar(int id)
            throws EmpleadoNoEncontradoException,
                   EmpleadoYaInactivoException, SQLException {

        Empleado e = dao.ListarPorId(id);

        if (e == null) {
            throw new EmpleadoNoEncontradoException("El empleado no existe");
        }

        if (!e.isActivo()) {
            throw new EmpleadoYaInactivoException("El empleado ya esta inactivo");
        }

        dao.Eliminar(id);
    }

    public Empleado ListarPorId(int id)
            throws EmpleadoNoEncontradoException, SQLException {

        Empleado e = dao.ListarPorId(id);

        if (e == null) {
            throw new EmpleadoNoEncontradoException("El empleado no existe");
        }

        return e;
    }

    public List<Empleado> ListarTodo() throws SQLException {
        return dao.ListarTodo();
    }
}
