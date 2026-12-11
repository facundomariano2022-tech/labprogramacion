
package dao;

import modelo.Empleado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDaoImpl implements EmpleadoDao {

    public Connection ConexionBd() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/globant_db";
        String usuario = "root";
        String password = "";

        return DriverManager.getConnection(url, usuario, password);
    }

    @Override
    public void Crear(Empleado e) throws SQLException {
        String sql = "INSERT INTO empleados (nombre, apellido, dni, cargo, salario, activo) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getNombre());
            ps.setString(2, e.getApellido());
            ps.setInt(3, e.getDni());
            ps.setString(4, e.getCargo());
            ps.setDouble(5, e.getSalario());
            ps.setBoolean(6, true);

            ps.executeUpdate();
        }
    }

    @Override
    public void Actualizar(Empleado e) throws SQLException {
        String sql = "UPDATE empleados SET nombre=?, apellido=?, dni=?, cargo=?, salario=? WHERE id=?";

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getNombre());
            ps.setString(2, e.getApellido());
            ps.setInt(3, e.getDni());
            ps.setString(4, e.getCargo());
            ps.setDouble(5, e.getSalario());
            ps.setInt(6, e.getId());

            ps.executeUpdate();
        }
    }

    @Override
    public void Eliminar(int id) throws SQLException {
        String sql = "UPDATE empleados SET activo=false WHERE id=?";

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public Empleado ListarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM empleados WHERE id=?";

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirEmpleado(rs);
                }
            }
        }

        return null;
    }

    @Override
    public List<Empleado> ListarTodo() throws SQLException {
        List<Empleado> lista = new ArrayList<>();

        String sql = "SELECT * FROM empleados WHERE activo=true";

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirEmpleado(rs));
            }
        }

        return lista;
    }

    @Override
    public Empleado BuscarPorDni(int dni) throws SQLException {
        String sql = "SELECT * FROM empleados WHERE dni=?";

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, dni);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return convertirEmpleado(rs);
                }
            }
        }

        return null;
    }

    private Empleado convertirEmpleado(ResultSet rs) throws SQLException {
        return new Empleado(
            rs.getInt("id"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getInt("dni"),
            rs.getString("cargo"),
            rs.getDouble("salario"),
            rs.getBoolean("activo")
        );
    }
}
