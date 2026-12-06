public class FacturacionTienda {

    // Tipos de cliente
    public static final int CLIENTE_ESTUDIANTE = 1;
    public static final int CLIENTE_JUBILADO = 2;

    // Porcentajes de descuento
    public static final double DESCUENTO_ESTUDIANTE = 0.10;
    public static final double DESCUENTO_JUBILADO = 0.15;

    // Recargo por envio urgente a domicilio
    public static final double GASTOS_ENVIO_URGENTE = 4.95;

    // Multiplicador del IVA general (21%)
    public static final double FACTOR_IVA = 1.21;

    public static void main(String[] args) {
        // Prueba de funcionamiento:
        // precioBase = 100.0, unidades = 2, tipoCliente = 1 (estudiante), conEnvio = true
        double resultado = calcularImporteTotal(100.0, 2, CLIENTE_ESTUDIANTE, true);
        System.out.println("Importe total a pagar: " + resultado);
    }

    public static double calcularImporteTotal(double precioBase, int unidades, int tipoCliente, boolean conEnvio) {
        double subtotal = precioBase * unidades;
        subtotal = aplicarDescuento(subtotal, tipoCliente);
        subtotal = aplicarGastosEnvio(subtotal, conEnvio);
        double total = aplicarIva(subtotal);
        return total;
    }

    public static double aplicarDescuento(double subtotal, int tipoCliente) {
        if (tipoCliente == CLIENTE_ESTUDIANTE) {
            subtotal = subtotal - (subtotal * DESCUENTO_ESTUDIANTE);
        } else if (tipoCliente == CLIENTE_JUBILADO) {
            subtotal = subtotal - (subtotal * DESCUENTO_JUBILADO);
        }
        return subtotal;
    }

    public static double aplicarGastosEnvio(double subtotal, boolean conEnvio) {
        if (conEnvio) {
            subtotal = subtotal + GASTOS_ENVIO_URGENTE;
        }
        return subtotal;
    }

    public static double aplicarIva(double subtotal) {
        return subtotal * FACTOR_IVA;
    }
}
