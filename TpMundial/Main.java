import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Mundial mundial = new Mundial();

        try {
            DirectorTecnico dt1 = new DirectorTecnico(
                    "Lionel Scaloni", 48, "Argentina");

            Seleccion argentina = new Seleccion(
                    "Argentina", "America", 0, 26, true, dt1);

            Seleccion brasil = new Seleccion(
                    "Brasil", "America", 0, 10, true, null);

            mundial.agregarSeleccion(argentina);
            mundial.agregarSeleccion(brasil);

            // Consigna 1
            System.out.println("Ingrese la posicion de la seleccion:");
            int posicion = teclado.nextInt();
            mundial.consultarSeleccion(posicion);

            // Consigna 2
            System.out.println("Ingrese la posicion de la seleccion:");
            posicion = teclado.nextInt();

            teclado.nextLine();

            System.out.println("Ingrese los nuevos puntos:");
            String puntos = teclado.nextLine();

            mundial.actualizarPuntos(posicion, puntos);

            // Consigna 3
            System.out.println("Ingrese la posicion de la seleccion:");
            posicion = teclado.nextInt();

            mundial.consultarDirectorTecnico(posicion);

            // Consigna 4
            mundial.validarJugadores(argentina, 26);

            // Consigna 5
            try {
                brasil.disputarPartido();
            } catch (JugadoresInsuficientesException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Control del partido finalizado.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            teclado.close();
        }
    }
}
