
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VendedorDAO {

    public void insertar(Vendedor vendedor) {

        try {

            Connection conexion = Conexion.conectar();

            String sql = "INSERT INTO vendedores (nombre, apellido, dni, rubro, actual) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, vendedor.getNombre());
            ps.setString(2, vendedor.getApellido());
            ps.setInt(3, vendedor.getDni());
            ps.setString(4, vendedor.getRubro());
            ps.setBoolean(5, vendedor.isActual());

            ps.executeUpdate();

            conexion.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void eliminar(int id) {

        try {

            Connection conexion = Conexion.conectar();

            String sql = "DELETE FROM vendedores WHERE id = ?";

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            conexion.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void modificar(int id, String apellido, String rubro) {

        try {

            Connection conexion = Conexion.conectar();

            String sql = "UPDATE vendedores SET apellido = ?, rubro = ? WHERE id = ?";

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, apellido);
            ps.setString(2, rubro);
            ps.setInt(3, id);

            ps.executeUpdate();

            conexion.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void listar() {

        try {

            Connection conexion = Conexion.conectar();

            String sql = "SELECT * FROM vendedores";

            PreparedStatement ps = conexion.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Apellido: " + rs.getString("apellido"));
                System.out.println("DNI: " + rs.getInt("dni"));
                System.out.println("Rubro: " + rs.getString("rubro"));
                System.out.println("Actual: " + rs.getBoolean("actual"));

                System.out.println("-------------------");
            }

            conexion.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}