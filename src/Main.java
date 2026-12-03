import java.util.List;

public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("007001234000998811", List.of("Leonel Arce"), 150000.0, 80000.0);
        CajeroAutomatico atm = new CajeroAutomatico("ATM-Centro-01", cuenta);

        atm.extraerDinero(50000.0); // Exitosa
        atm.extraerDinero(120000.0); // Rechazada por superar límite
        System.out.println(cuenta);
    }
}