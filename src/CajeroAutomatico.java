public class CajeroAutomatico {
    private String idCajero;
    private CuentaBancaria cuentaActiva;

    public CajeroAutomatico(String idCajero, CuentaBancaria cuentaActiva) {
        this.idCajero = idCajero;
        this.cuentaActiva = cuentaActiva;
    }

    public void extraerDinero(double monto) {
        System.out.println("[ATM " + idCajero + "] Solicitando extracción de $" + monto);
        boolean ok = cuentaActiva.debitar(monto);
        if (ok) {
            System.out.println("[ATM " + idCajero + "] Dispense su dinero.");
        } else {
            System.out.println("[ATM " + idCajero + "] Operación cancelada.");
        }
    }
}