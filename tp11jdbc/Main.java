
public class Main {

    public static void main(String[] args) {

        VendedorDAO dao = new VendedorDAO();

        Vendedor v1 = new Vendedor(0, "Jorge", "Lopez", 12345678, "Muebles", true);
        Vendedor v2 = new Vendedor(0, "Martin", "Perez", 23456789, "Ropa", true);
        Vendedor v3 = new Vendedor(0, "Lucas", "Gomez", 34567890, "Tecnologia", false);
        Vendedor v4 = new Vendedor(0, "Pedro", "Diaz", 45678901, "Deportes", true);
        Vendedor v5 = new Vendedor(0, "Carlos", "Ruiz", 56789012, "Alimentos", true);

        dao.insertar(v1);
        dao.insertar(v2);
        dao.insertar(v3);
        dao.insertar(v4);
        dao.insertar(v5);

        dao.eliminar(4);

        dao.modificar(2, "Rodriguez", "Informatica");

        dao.listar();
    }
}
