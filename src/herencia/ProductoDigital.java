package herencia;

public class ProductoDigital extends Producto {

    String formato;

    public ProductoDigital(String nombre, double precio, String formato) {
        super(nombre, precio);
        this.formato = formato;
    }

    @Override
    public void mostrarDescripcion() {
        System.out.println("Producto digital: " + nombre + " | Precio: Q" + precio + " | Formato: " + formato);
    }
}
