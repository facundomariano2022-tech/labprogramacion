public class Seleccion {

    private String nombre;
    private String continente;
    private int puntos;
    private int jugadoresConvocados;
    private boolean clasificada;
    private DirectorTecnico directorTecnico;

    public Seleccion(String nombre, String continente, int puntos,
            int jugadoresConvocados, boolean clasificada,
            DirectorTecnico directorTecnico) throws Exception {

        this.nombre = nombre;
        this.continente = continente;
        this.puntos = puntos;
        this.clasificada = clasificada;
        this.directorTecnico = directorTecnico;

        validarJugadores(jugadoresConvocados);
        this.jugadoresConvocados = jugadoresConvocados;
    }

    public void validarJugadores(int cantidad) throws Exception {
        if (cantidad < 1 || cantidad > 26) {
            throw new Exception("La cantidad de jugadores debe estar entre 1 y 26.");
        }
    }

    public void actualizarPuntos(int puntos) {
        this.puntos = puntos;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Continente: " + continente);
        System.out.println("Puntos: " + puntos);
        System.out.println("Jugadores convocados: " + jugadoresConvocados);
        System.out.println("Clasificada: " + clasificada);
    }

    public void consultarDirectorTecnico() {
        directorTecnico.mostrarDatos();
    }

    public void disputarPartido() throws JugadoresInsuficientesException {
        if (jugadoresConvocados < 11) {
            throw new JugadoresInsuficientesException(
                    "La seleccion no tiene suficientes jugadores para disputar un partido.");
        }

        System.out.println("La seleccion puede disputar el partido.");
    }
}
