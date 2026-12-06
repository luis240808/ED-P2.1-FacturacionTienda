/**
 * Calcula el importe final que tiene que pagar un cliente de la tienda.
 * Aplica el descuento segun el tipo de cliente, el recargo del envio urgente y el IVA.
 *
 * @author Luis Mortari
 * @version 1.0
 */
public class FacturacionTienda {

    /** Codigo del cliente estudiante. */
    public static final int CLIENTE_ESTUDIANTE = 1;

    /** Codigo del cliente jubilado. */
    public static final int CLIENTE_JUBILADO = 2;

    /** Codigo del cliente de familia numerosa. */
    public static final int CLIENTE_FAMILIA_NUMEROSA = 3;

    /** Codigo del cliente VIP. */
    public static final int CLIENTE_VIP = 4;

    /** Descuento del estudiante (10%). */
    public static final double DESCUENTO_ESTUDIANTE = 0.10;

    /** Descuento del jubilado (15%). */
    public static final double DESCUENTO_JUBILADO = 0.15;

    /** Descuento de familia numerosa (12%). */
    public static final double DESCUENTO_FAMILIA_NUMEROSA = 0.12;

    /** Descuento del cliente VIP (20%). */
    public static final double DESCUENTO_VIP = 0.20;

    /** Recargo en euros por el envio urgente a domicilio. */
    public static final double GASTOS_ENVIO_URGENTE = 4.95;

    /** Multiplicador para sumar el IVA general del 21%. */
    public static final double FACTOR_IVA = 1.21;

    /**
     * Metodo principal. Hace una prueba con un estudiante que compra 2 unidades de 100 euros con envio.
     *
     * @param args argumentos de la linea de comandos (no se usan)
     */
    public static void main(String[] args) {
        // Prueba de funcionamiento:
        // precioBase = 100.0, unidades = 2, tipoCliente = 1 (estudiante), conEnvio = true
        double resultado = calcularImporteTotal(100.0, 2, CLIENTE_ESTUDIANTE, true);
        System.out.println("Importe total a pagar: " + resultado);
    }

    /**
     * Calcula el importe total a pagar con el descuento, el envio y el IVA.
     *
     * @param precioBase precio de una unidad del producto
     * @param unidades numero de unidades que se compran
     * @param tipoCliente tipo de cliente (1 estudiante, 2 jubilado, 3 familia numerosa, 4 VIP, otro sin descuento)
     * @param conEnvio true si el cliente quiere envio urgente a domicilio
     * @return el importe final con el IVA incluido
     */
    public static double calcularImporteTotal(double precioBase, int unidades, int tipoCliente, boolean conEnvio) {
        double subtotal = precioBase * unidades;
        subtotal = aplicarDescuento(subtotal, tipoCliente);
        subtotal = aplicarGastosEnvio(subtotal, conEnvio);
        double total = aplicarIva(subtotal);
        return total;
    }

    /**
     * Aplica el descuento que le toca al cliente segun su tipo.
     *
     * @param subtotal importe antes del descuento
     * @param tipoCliente tipo de cliente
     * @return el importe con el descuento aplicado
     */
    public static double aplicarDescuento(double subtotal, int tipoCliente) {
        if (tipoCliente == CLIENTE_ESTUDIANTE) {
            subtotal = subtotal - (subtotal * DESCUENTO_ESTUDIANTE);
        } else if (tipoCliente == CLIENTE_JUBILADO) {
            subtotal = subtotal - (subtotal * DESCUENTO_JUBILADO);
        } else if (tipoCliente == CLIENTE_FAMILIA_NUMEROSA) {
            subtotal = subtotal - (subtotal * DESCUENTO_FAMILIA_NUMEROSA);
        } else if (tipoCliente == CLIENTE_VIP) {
            subtotal = subtotal - (subtotal * DESCUENTO_VIP);
        }
        return subtotal;
    }

    /**
     * Suma los gastos de envio urgente si el cliente los ha pedido.
     *
     * @param subtotal importe antes del envio
     * @param conEnvio true si hay envio urgente
     * @return el importe con el envio sumado o igual si no hay envio
     */
    public static double aplicarGastosEnvio(double subtotal, boolean conEnvio) {
        if (conEnvio) {
            subtotal = subtotal + GASTOS_ENVIO_URGENTE;
        }
        return subtotal;
    }

    /**
     * Aplica el IVA general del 21%.
     *
     * @param subtotal importe sin IVA
     * @return el importe con el IVA incluido
     */
    public static double aplicarIva(double subtotal) {
        return subtotal * FACTOR_IVA;
    }
}
