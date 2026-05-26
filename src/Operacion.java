/**
 * Representa una operacion realizada sobre una cuenta bancaria.
 * Cada operacion guarda el tipo, la cantidad, la fecha y el
 * resultado de la operacion.
 */
public class Operacion {

    private String tipo;
    private double cantidad;
    private String fecha;
    private String resultado;

    /**
     * Crea una nueva operacion con sus datos.
     *
     * @param tipo       tipo de operacion, por ejemplo ingreso o retirada
     * @param cantidad   cantidad de dinero implicada en la operacion
     * @param fecha      fecha en la que se realiza la operacion
     * @param resultado  resultado final de la operacion
     */
    public Operacion(String tipo, double cantidad, String fecha, String resultado) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.resultado = resultado;
    }

    /**
     * Devuelve un resumen en forma de texto de la operacion,
     * util para mostrarla por pantalla o registrarla.
     *
     * @return resumen con tipo, cantidad, fecha y resultado
     */
    public String obtenerResumen() {
        return "Operacion: " + tipo
                + " | Cantidad: " + cantidad
                + " | Fecha: " + fecha
                + " | Resultado: " + resultado;
    }
}
