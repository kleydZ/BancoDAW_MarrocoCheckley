/**
 * Representa una cuenta bancaria generica. Es una clase abstracta:
 * no puede instanciarse directamente, sino a traves de sus subclases
 * CuentaCorriente y CuentaAhorro, que son las que definen el tipo
 * concreto de cuenta.
 */
public abstract class CuentaBancaria {

    private String iban;
    private double saldo;
    private Cliente titular;

    /**
     * Crea una cuenta bancaria con su IBAN, su titular y un saldo inicial.
     *
     * @param iban          numero de cuenta IBAN
     * @param titular       cliente titular de la cuenta
     * @param saldoInicial  saldo con el que se abre la cuenta
     */
    public CuentaBancaria(String iban, Cliente titular, double saldoInicial) {
        this.iban = iban;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    /**
     * Devuelve el saldo actual de la cuenta.
     *
     * @return saldo disponible
     */
    public double obtenerSaldo() {
        return saldo;
    }

    /**
     * Devuelve el IBAN de la cuenta.
     *
     * @return numero de cuenta IBAN
     */
    public String obtenerIban() {
        return iban;
    }

    /**
     * Devuelve el cliente titular de la cuenta.
     *
     * @return objeto Cliente asociado a la cuenta
     */
    public Cliente obtenerTitular() {
        return titular;
    }

    /**
     * Ingresa una cantidad de dinero en la cuenta. La validacion completa
     * con codigos de error se implementara en la Entrega 3. De momento,
     * se suma la cantidad al saldo y se devuelve 0 indicando exito.
     *
     * @param cantidad cantidad a ingresar
     * @return codigo 0 si el ingreso se ha realizado correctamente
     */
    public int ingresar(double cantidad) {
        saldo = saldo + cantidad;
        return 0;
    }

    /**
     * Retira una cantidad de dinero de la cuenta. La validacion completa
     * con codigos de error se implementara en la Entrega 3. De momento,
     * se resta la cantidad al saldo y se devuelve 0 indicando exito.
     *
     * @param cantidad cantidad a retirar
     * @return codigo 0 si la retirada se ha realizado correctamente
     */
    public int retirar(double cantidad) {
        saldo = saldo - cantidad;
        return 0;
    }

    /**
     * Devuelve el tipo de cuenta, corriente o ahorro. Es un metodo abstracto
     * y cada subclase esta obligada a implementarlo a su manera.
     *
     * @return cadena con el tipo de cuenta
     */
    public abstract String obtenerTipoCuenta();
}
