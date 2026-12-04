public class Tutor {

    private String nombre;
    private String telefono;

    public Tutor(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public void mostrarDatos() {
        System.out.println("Nombre del tutor: " + nombre);
        System.out.println("Telefono: " + telefono);
    }
}
