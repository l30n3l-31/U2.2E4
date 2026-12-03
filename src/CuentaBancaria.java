import java.util.List;

public class CuentaBancaria {
    private String cbu;
    private List<String> titulares;
    private double saldo;
    private double limiteExtraccion;

    public CuentaBancaria(String cbu, List<String> titulares, double saldoInicial, double limiteExtraccion) {
        this.cbu = cbu;
        this.titulares = titulares;
        this.saldo = Math.max(0, saldoInicial);
        this.limiteExtraccion = limiteExtraccion;
    }

    public String getCbu() {
        return cbu;
    }

    public double getSaldo() {
        return saldo;
    }

    public void acreditar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("[Cuenta " + cbu + "] Acreditados $" + monto + ". Saldo actual: $" + saldo);
        }
    }

    public boolean debitar(double monto) {
        if (monto <= 0) {
            System.out.println("[Cuenta " + cbu + "] Monto inválido.");
            return false;
        }
        if (monto > limiteExtraccion) {
            System.out.println("[Cuenta " + cbu + "] Rechazado: $" + monto + " supera el límite de extracción ($" + limiteExtraccion + ").");
            return false;
        }
        if (monto > saldo) {
            System.out.println("[Cuenta " + cbu + "] Rechazado: saldo insuficiente (Disponible: $" + saldo + ").");
            return false;
        }
        saldo -= monto;
        System.out.println("[Cuenta " + cbu + "] Debitados $" + monto + ". Saldo restante: $" + saldo);
        return true;
    }

    @Override
    public String toString() {
        return "Cuenta CBU " + cbu + " | Titulares: " + titulares + " | Saldo: $" + saldo;
    }
}