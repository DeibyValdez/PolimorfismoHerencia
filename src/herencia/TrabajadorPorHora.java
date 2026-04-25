package herencia;

public class TrabajadorPorHora extends Trabajador {

    double horasTrabajadas;
    double pagoPorHora;

    public TrabajadorPorHora(double horasTrabajadas, double pagoPorHora) {
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * pagoPorHora;
    }
}
