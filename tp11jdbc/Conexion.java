
import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection conectar() {

        Connection conexion = null;

        try {
            conexion = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/empresa",
                "root",
                ""
            );

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return conexion;
    }
}