import java.util.ArrayList;

public class Mundial {

    private ArrayList<Seleccion> selecciones;

    public Mundial() {
        selecciones = new ArrayList<Seleccion>();
    }

    public void agregarSeleccion(Seleccion seleccion) {
        selecciones.add(seleccion);
    }

    public void consultarSeleccion(int posicion) {
        try {
            selecciones.get(posicion).mostrarDatos();
        } catch (IndexOutOfBoundsException e) {
            System.out.println("La posicion ingresada no existe.");
        } finally {
            System.out.println("Consulta finalizada.");
        }
    }

    public void actualizarPuntos(int posicion, String puntos) {
        try {
            int nuevosPuntos = Integer.parseInt(puntos);
            selecciones.get(posicion).actualizarPuntos(nuevosPuntos);
            System.out.println("Puntos actualizados correctamente.");
        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un valor numerico.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("La seleccion no existe.");
        } finally {
            System.out.println("Operacion finalizada.");
        }
    }

    public void consultarDirectorTecnico(int posicion) {
        try {
            selecciones.get(posicion).consultarDirectorTecnico();
        } catch (NullPointerException e) {
            System.out.println("La seleccion no tiene director tecnico asignado.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("La seleccion no existe.");
        } finally {
            System.out.println("Consulta finalizada.");
        }
    }

    public void validarJugadores(Seleccion seleccion, int cantidad) {
        try {
            seleccion.validarJugadores(cantidad);
            System.out.println("Cantidad de jugadores valida.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Validacion finalizada.");
        }
    }
}
