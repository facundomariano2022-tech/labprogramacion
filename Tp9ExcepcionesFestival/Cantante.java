public class Cantante implements Contratable {

    private String nombre;
    private String generoMusical;
    private int cachet;
    private int cancionesProgramadas;
    private String manager;
    private String escenario;

    public Cantante(String nombre, String generoMusical, int cachet,
            int cancionesProgramadas, String manager) {

        this.nombre = nombre;
        this.generoMusical = generoMusical;
        this.cachet = cachet;
        this.cancionesProgramadas = cancionesProgramadas;
        this.manager = manager;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCancionesProgramadas() {
        return cancionesProgramadas;
    }

    public String getManager() {
        return manager;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Genero musical: " + generoMusical);
        System.out.println("Cachet: " + cachet);
        System.out.println("Canciones programadas: " + cancionesProgramadas);
        System.out.println("Manager: " + manager);
    }

    @Override
    public void liquidarHonorarios(double impuestos) throws IllegalArgumentException {

        if (impuestos < 0 || impuestos > 100) {
            throw new IllegalArgumentException("El impuesto debe estar entre 0 y 100.");
        }

        double total = cachet - (cachet * impuestos / 100);

        System.out.println("Honorarios finales de " + nombre + ": " + total);
    }

    @Override
    public void asignarEscenario(String nombreEscenario) throws NullPointerException {

        if (nombreEscenario == null) {
            throw new NullPointerException("El escenario no puede ser nulo.");
        }

        escenario = nombreEscenario;

        System.out.println(nombre + " fue asignado al escenario " + escenario);
    }

    public void consultarManager() {
        System.out.println("Manager: " + manager.toString());
    }
}
