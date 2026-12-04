import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Escuela escuela = new Escuela();

        try {
            Tutor tutor1 = new Tutor("Juan Perez", "1122334455");

            Alumno alumno1 = new Alumno(
                    "45123456", "Pedro Gomez", "5to A", 10, "Regular", tutor1);

            Alumno alumno2 = new Alumno(
                    "46123456", "Lucas Lopez", "5to B", 27, "Libre", null);

            escuela.agregarAlumno(alumno1);
            escuela.agregarAlumno(alumno2);

            // Consigna 1
            System.out.println("Ingrese la posicion del alumno:");
            int posicion = teclado.nextInt();
            escuela.consultarAlumno(posicion);

            // Consigna 2
            System.out.println("Ingrese la posicion del alumno:");
            posicion = teclado.nextInt();

            teclado.nextLine();

            System.out.println("Ingrese la cantidad de inasistencias:");
            String cantidad = teclado.nextLine();

            escuela.registrarInasistencias(posicion, cantidad);

            // Consigna 3
            System.out.println("Ingrese la posicion del alumno:");
            posicion = teclado.nextInt();

            escuela.consultarTutor(posicion);

            // Consigna 4
            escuela.validarInasistencias(alumno1, 10);

            // Consigna 5
            try {
                alumno2.operacionAcademicaEspecial();
            } catch (AlumnoLibreException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Control academico finalizado.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            teclado.close();
        }
    }
}
