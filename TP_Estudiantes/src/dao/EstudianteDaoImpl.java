
package dao;

import modelo.Estudiante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDaoImpl implements EstudianteDao {

    public Connection ConexionBd() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/escuela";
        String usuario = "root";
        String password = "";

        return DriverManager.getConnection(url, usuario, password);
    }

    @Override
    public void Crear(Estudiante e) {
        String sql = "INSERT INTO estudiantes (nombre, apellido, dni, curso) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getNombre());
            ps.setString(2, e.getApellido());
            ps.setInt(3, e.getDni());
            ps.setString(4, e.getCurso());

            ps.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void Actualizar(Estudiante e) {
        String sql = "UPDATE estudiantes SET nombre=?, apellido=?, dni=?, curso=? WHERE id=?";

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getNombre());
            ps.setString(2, e.getApellido());
            ps.setInt(3, e.getDni());
            ps.setString(4, e.getCurso());
            ps.setInt(5, e.getId());

            ps.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void Eliminar(int id) {
        String sql = "DELETE FROM estudiantes WHERE id=?";

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public Estudiante ListarPorId(int id) {
        String sql = "SELECT * FROM estudiantes WHERE id=?";
        Estudiante estudiante = null;

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                estudiante = new Estudiante(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getInt("dni"),
                    rs.getString("curso")
                );
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return estudiante;
    }

    @Override
    public List<Estudiante> ListarTodo() {
        List<Estudiante> lista = new ArrayList<>();

        String sql = "SELECT * FROM estudiantes";

        try (Connection con = ConexionBd();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Estudiante e = new Estudiante(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getInt("dni"),
                    rs.getString("curso")
                );

                lista.add(e);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return lista;
    }
}