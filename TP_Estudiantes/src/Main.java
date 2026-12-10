
import service.EstudianteService;
import modelo.Estudiante;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        EstudianteService service = new EstudianteService();

        // Registrar 10 estudiantes
        service.Registrar("Juan", "Perez", 40111222, "5A");
        service.Registrar("Maria", "Lopez", 40222333, "5B");
        service.Registrar("Pedro", "Gomez", 40333444, "5A");
        service.Registrar("Lucia", "Diaz", 40444555, "5B");
        service.Registrar("Mateo", "Torres", 40555666, "5A");
        service.Registrar("Sofia", "Ruiz", 40666777, "5B");
        service.Registrar("Lucas", "Fernandez", 40777888, "5A");
        service.Registrar("Valentina", "Castro", 40888999, "5B");
        service.Registrar("Tomas", "Romero", 40999111, "5A");
        service.Registrar("Camila", "Sosa", 40111223, "5B");

        // Listar todos
        List<Estudiante> lista = service.ListarTodo();

        for (Estudiante e : lista) {
            System.out.println(e.getId() + " - " +
                e.getNombre() + " - " +
                e.getApellido() + " - " +
                e.getDni() + " - " +
                e.getCurso());
        }

        // Eliminar estudiante ID 4
        service.Eliminar(4);

        // Actualizar estudiante ID 6
        service.Actualizar(6, "Franco", "Perez", 45678912, "6A");

        // Actualizar estudiante ID 8
        service.Actualizar(8, "Agustina", "Lopez", 46789123, "6B");

        // Listar nuevamente
        System.out.println("LISTADO FINAL");

        lista = service.ListarTodo();

        for (Estudiante e : lista) {
            System.out.println(e.getId() + " - " +
                e.getNombre() + " - " +
                e.getApellido() + " - " +
                e.getDni() + " - " +
                e.getCurso());
        }
    }
}