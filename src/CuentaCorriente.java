/**
 * Representa una cuenta corriente. Hereda de CuentaBancaria
 * y añade una comision de mantenimiento propia de este tipo
 * de cuenta.
 */
public class CuentaCorriente extends CuentaBancaria {

    private double comisionMantenimiento;

    /**
     * Crea una cuenta corriente con su IBAN, titular, saldo inicial
     * y la comision de mantenimiento que se le aplica.
     *
     * @param iban                   numero de cuenta IBAN
     * @param titular                cliente titular de la cuenta
     * @param saldoInicial           saldo con el que se abre la cuenta
     * @param comisionMantenimiento  comision de mantenimiento aplicada
     */
    public CuentaCorriente(String iban, Cliente titular, double saldoInicial, double comisionMantenimiento) {
        super(iban, titular, saldoInicial);
        this.comisionMantenimiento = comisionMantenimiento;
    }

    /**
     * Devuelve la comision de mantenimiento de la cuenta.
     *
     * @return comision de mantenimiento
     */
    public double obtenerComisionMantenimiento() {
        return comisionMantenimiento;
    }

    /**
     * Devuelve el tipo concreto de cuenta.
     *
     * @return cadena Corriente
     */
    @Override
    public String obtenerTipoCuenta() {
        return "Corriente";
    }
}
