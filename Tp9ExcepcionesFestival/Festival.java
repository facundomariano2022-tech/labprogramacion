import java.util.ArrayList;

public class Festival {

    private ArrayList<Cantante> cantantes;

    public Festival() {
        cantantes = new ArrayList<Cantante>();
    }

    public void agregarCantante(Cantante cantante) {
        cantantes.add(cantante);
    }

    public void realizarSoundcheck(Cantante cantante) throws EspectaculoCortoException {

        if (cantante.getCancionesProgramadas() < 5) {
            throw new EspectaculoCortoException(
                    cantante.getNombre() + " tiene menos de 5 canciones programadas.");
        }

        System.out.println(cantante.getNombre() + " puede realizar su presentacion.");
    }

    public void procesarCantantes() {

        for (Cantante cantante : cantantes) {

            try {
                cantante.mostrarDatos();

                realizarSoundcheck(cantante);

            } catch (EspectaculoCortoException e) {
                System.out.println(e.getMessage());

            } finally {
                System.out.println("Procesamiento del cantante finalizado.");
                System.out.println("-------------------------");
            }
        }
    }
}
