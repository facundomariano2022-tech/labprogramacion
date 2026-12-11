
import service.EmpleadoService;
import modelo.Empleado;
import excepciones.*;
import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        EmpleadoService service = new EmpleadoService();

        try {

            // Registrar empleados
            service.Registrar("Juan", "Perez", 40111222, "Analista", 900000);
            service.Registrar("Maria", "Lopez", 40222333, "Desarrollador", 1200000);
            service.Registrar("Pedro", "Gomez", 40333444, "Gerente", 2000000);

            // Listar empleados
            System.out.println("LISTA DE EMPLEADOS");

            List<Empleado> lista = service.ListarTodo();

            for (Empleado e : lista) {
                System.out.println(e.getId() + " - " +
                    e.getNombre() + " - " +
                    e.getApellido() + " - " +
                    e.getDni() + " - " +
                    e.getCargo() + " - " +
                    e.getSalario());
            }

            // DNI duplicado
            try {
                service.Registrar("Carlos", "Diaz", 40111222, "Analista", 900000);
            } catch (DniDuplicadoException e) {
                System.out.println(e.getMessage());
            }

            // Cargo inválido
            try {
                service.Registrar("Lucas", "Ruiz", 40444555, "Programador", 900000);
            } catch (CargoInvalidoException e) {
                System.out.println(e.getMessage());
            }

            // DNI inválido
            try {
                service.Registrar("Ana", "Sosa", 123, "Analista", 900000);
            } catch (DniInvalidoException e) {
                System.out.println(e.getMessage());
            }

            // Salario inválido
            try {
                service.Registrar("Tomas", "Diaz", 40555666, "Analista", 0);
            } catch (SalarioInvalidoException e) {
                System.out.println(e.getMessage());
            }

            // Actualizar un ID inexistente
            try {
                service.Actualizar(999, "Juan", "Perez",
                    40111222, "Analista", 1000000);
            } catch (EmpleadoNoEncontradoException e) {
                System.out.println(e.getMessage());
            }

            // Actualizar empleado existente
            int id = lista.get(0).getId();

            service.Actualizar(id, "Juan", "Perez",
                40111222, "Gerente", 1500000);

            // Eliminar dos veces
            try {
                service.Eliminar(id);
                System.out.println("Empleado eliminado correctamente");

                service.Eliminar(id);

            } catch (EmpleadoYaInactivoException e) {
                System.out.println(e.getMessage());
            }

            // Listado final
            System.out.println("LISTADO FINAL");

            lista = service.ListarTodo();

            for (Empleado e : lista) {
                System.out.println(e.getId() + " - " +
                    e.getNombre() + " - " +
                    e.getApellido());
            }

        } catch (DniInvalidoException | DniDuplicadoException |
                 SalarioInvalidoException | CargoInvalidoException |
                 EmpleadoNoEncontradoException | SQLException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
