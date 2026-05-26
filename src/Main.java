
public class Main {

    public static void main(String[] args) {

        Cliente cliente1 = new Cliente("12345678A", "Ana", "Lopez", "ana@email.com");

        CuentaCorriente cuenta1 = new CuentaCorriente("ES001", cliente1, 100, 12);
        CuentaAhorro cuenta2 = new CuentaAhorro("ES002", cliente1, 500, 2.5);

        System.out.println("Cliente: " + cliente1.obtenerNombreCompleto());
        System.out.println("DNI: " + cliente1.obtenerDni());
        System.out.println("Email: " + cliente1.obtenerEmail());
        System.out.println("---");
        System.out.println("Cuenta: " + cuenta1.obtenerTipoCuenta());
        System.out.println("Saldo cuenta corriente: " + cuenta1.obtenerSaldo());
        System.out.println("---");
        System.out.println("Cuenta: " + cuenta2.obtenerTipoCuenta());
        System.out.println("Saldo cuenta ahorro: " + cuenta2.obtenerSaldo());
    }
}
