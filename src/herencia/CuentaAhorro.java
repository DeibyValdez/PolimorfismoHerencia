package herencia;

public class CuentaAhorro extends Cuenta {

    public CuentaAhorro(double saldo) {
        super(saldo);
    }

    @Override
    public void depositar(double monto) {
        double montoConInteres = monto + (monto * 0.05);
        saldo += montoConInteres;
        System.out.println("Depósito con interés del 5%. Nuevo saldo: Q" + saldo);
    }
}
