/**
 * Representa una cuenta de ahorro. Hereda de CuentaBancaria
 * y añade un interes anual propio de este tipo de cuenta.
 */
public class CuentaAhorro extends CuentaBancaria {

    private double interesAnual;

    /**
     * Crea una cuenta de ahorro con su IBAN, titular, saldo inicial
     * y el interes anual que se le aplica.
     *
     * @param iban          numero de cuenta IBAN
     * @param titular       cliente titular de la cuenta
     * @param saldoInicial  saldo con el que se abre la cuenta
     * @param interesAnual  interes anual aplicado a la cuenta
     */
    public CuentaAhorro(String iban, Cliente titular, double saldoInicial, double interesAnual) {
        super(iban, titular, saldoInicial);
        this.interesAnual = interesAnual;
    }

    /**
     * Devuelve el interes anual de la cuenta.
     *
     * @return interes anual
     */
    public double obtenerInteresAnual() {
        return interesAnual;
    }

    /**
     * Devuelve el tipo concreto de cuenta.
     *
     * @return cadena Ahorro
     */
    @Override
    public String obtenerTipoCuenta() {
        return "Ahorro";
    }
}
