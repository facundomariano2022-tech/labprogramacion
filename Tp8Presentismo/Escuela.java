import java.util.ArrayList;

public class Escuela {

    private ArrayList<Alumno> alumnos;

    public Escuela() {
        alumnos = new ArrayList<Alumno>();
    }

    public void agregarAlumno(Alumno alumno) {
        alumnos.add(alumno);
    }

    public void consultarAlumno(int posicion) {
        try {
            alumnos.get(posicion).mostrarDatos();
        } catch (IndexOutOfBoundsException e) {
            System.out.println("La posicion ingresada no existe.");
        } finally {
            System.out.println("Consulta finalizada.");
        }
    }

    public void registrarInasistencias(int posicion, String cantidad) {
        try {
            int nuevasInasistencias = Integer.parseInt(cantidad);
            alumnos.get(posicion).registrarInasistencias(nuevasInasistencias);
            System.out.println("Inasistencias registradas correctamente.");
        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un valor numerico.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("El alumno no existe.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Operacion finalizada.");
        }
    }

    public void consultarTutor(int posicion) {
        try {
            alumnos.get(posicion).consultarTutor();
        } catch (NullPointerException e) {
            System.out.println("El alumno no tiene tutor registrado.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("El alumno no existe.");
        } finally {
            System.out.println("Consulta finalizada.");
        }
    }

    public void validarInasistencias(Alumno alumno, int cantidad) {
        try {
            alumno.validarInasistencias(cantidad);
            System.out.println("Cantidad de inasistencias valida.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Validacion finalizada.");
        }
    }
}
