public class CuentaBancaria {
    private double saldo;

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
        } else {
            System.out.println("La cantidad a depositar debe ser positiva.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > saldo) {
            System.out.println("Fondos insuficientes. No se puede retirar más de lo disponible.");
        } else if (cantidad <= 0) {
            System.out.println("La cantidad a retirar debe ser positiva.");
        } else {
            saldo -= cantidad;
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
