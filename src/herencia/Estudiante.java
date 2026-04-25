package herencia;

public class Estudiante extends Persona {

    String carnet;
    String carrera;

    public Estudiante(String carnet, String carrera) {
        this.carnet = carnet;
        this.carrera = carrera;
    }

    @Override
    public void presentarse() {
        System.out.println("Hola, soy estudiante. Carnet: " + carnet + " | Carrera: " + carrera);
    }
}
