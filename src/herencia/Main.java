package herencia;


public class Main {

    public static void main(String[] args) {

        System.out.println("=== Ejercicio 1: Animal y Perro ===");
        Animal animal = new Perro();
        animal.hacerSonido();

        System.out.println("\n=== Ejercicio 2: Figura y Rectangulo ===");
        Figura figura = new Rectangulo(5, 3);
        System.out.println("Área del rectángulo (5x3): " + figura.area());

        System.out.println("\n=== Ejercicio 3: Empleado y Vendedor ===");
        Empleado empleado = new Vendedor("Carlos", 750.00);
        empleado.resumen();

        System.out.println("\n=== Ejercicio 4: Cuenta y CuentaAhorro ===");
        Cuenta cuenta = new CuentaAhorro(1000.00);
        cuenta.depositar(200.00);

        System.out.println("\n=== Ejercicio 5: Transporte y Avion ===");
        Transporte transporte = new Avion();
        transporte.moverse();

        System.out.println("\n=== Ejercicio 6: Persona y Estudiante ===");
        Persona persona = new Estudiante("0905-25-14041", "Ingeniería en Sistemas");
        persona.presentarse();

        System.out.println("\n=== Ejercicio 7: Vehiculo y Motocicleta ===");
        Vehiculo vehiculo = new Motocicleta();
        vehiculo.encender();

        System.out.println("\n=== Ejercicio 8: Producto y ProductoDigital ===");
        Producto producto = new ProductoDigital("Curso de Java", 150.00, "PDF");
        producto.mostrarDescripcion();

        System.out.println("\n=== Ejercicio 9: Instrumento y Guitarra ===");
        Instrumento instrumento = new Guitarra();
        instrumento.tocar();

        System.out.println("\n=== Ejercicio 10: Trabajador y TrabajadorPorHora ===");
        Trabajador trabajador = new TrabajadorPorHora(40, 25.00);
        System.out.println("Pago total: Q" + trabajador.calcularPago());
    }
}
