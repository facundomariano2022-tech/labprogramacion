public class DirectorTecnico {

    private String nombre;
    private int edad;
    private String nacionalidad;

    public DirectorTecnico(String nombre, int edad, String nacionalidad) {
        this.nombre = nombre;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
    }

    public void mostrarDatos() {
        System.out.println("Director Tecnico: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Nacionalidad: " + nacionalidad);
    }
}
