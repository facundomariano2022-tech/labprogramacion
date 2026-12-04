public class Main {

    public static void main(String[] args) {

        Festival festival = new Festival();

        String[][] datosCantantes = {
            {"Taylor Swift", "Pop", "1500000", "18", "Tree Paine"},
            {"Bad Bunny", "Reggaeton", "RECHAZADO", "12", "Noah Assad"},
            {"Coldplay", "Rock", "1200000", "3", "Phil Harvey"},
            {"Duki", "Trap", "500000", "14", null}
        };

        for (int i = 0; i < datosCantantes.length; i++) {

            try {

                String nombre = datosCantantes[i][0];
                String genero = datosCantantes[i][1];
                int cachet = Integer.parseInt(datosCantantes[i][2]);
                int canciones = Integer.parseInt(datosCantantes[i][3]);
                String manager = datosCantantes[i][4];

                Cantante cantante = new Cantante(
                        nombre, genero, cachet, canciones, manager);

                festival.agregarCantante(cantante);

                try {
                    cantante.consultarManager();
                } catch (NullPointerException e) {
                    System.out.println("El cantante no tiene manager registrado.");
                }

                try {
                    cantante.asignarEscenario("Escenario Principal");
                } catch (NullPointerException e) {
                    System.out.println(e.getMessage());
                }

                try {
                    cantante.liquidarHonorarios(10);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }

            } catch (NumberFormatException e) {

                System.out.println("Error numerico en los datos de " +
                        datosCantantes[i][0]);

            } finally {

                System.out.println("Carga de datos finalizada.");
                System.out.println("-------------------------");
            }
        }

        System.out.println("\nINICIO DEL FESTIVAL");

        festival.procesarCantantes();
    }
}
