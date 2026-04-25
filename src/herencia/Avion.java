package herencia;

public class Avion extends Transporte {

    @Override
    public void moverse() {
        System.out.println("El avión está volando a 900 km/h.");
    }
}
