public class Alumno {

    private String dni;
    private String nombreApellido;
    private String curso;
    private int inasistencias;
    private String estadoAcademico;
    private Tutor tutor;

    public Alumno(String dni, String nombreApellido, String curso,
            int inasistencias, String estadoAcademico, Tutor tutor)
            throws Exception {

        this.dni = dni;
        this.nombreApellido = nombreApellido;
        this.curso = curso;
        this.estadoAcademico = estadoAcademico;
        this.tutor = tutor;

        validarInasistencias(inasistencias);
        this.inasistencias = inasistencias;
    }

    public void validarInasistencias(int cantidad) throws Exception {
        if (cantidad < 0) {
            throw new Exception("Las inasistencias no pueden ser negativas.");
        }
    }

    public void registrarInasistencias(int cantidad) throws Exception {
        validarInasistencias(cantidad);
        this.inasistencias += cantidad;
    }

    public void mostrarDatos() {
        System.out.println("DNI: " + dni);
        System.out.println("Nombre y apellido: " + nombreApellido);
        System.out.println("Curso: " + curso);
        System.out.println("Inasistencias: " + inasistencias);
        System.out.println("Estado academico: " + estadoAcademico);
    }

    public void consultarTutor() {
        tutor.mostrarDatos();
    }

    public void operacionAcademicaEspecial() throws AlumnoLibreException {
        if (inasistencias > 25) {
            throw new AlumnoLibreException(
                    "El alumno esta libre por superar el limite de inasistencias.");
        }

        System.out.println("Operacion academica realizada correctamente.");
    }
}
