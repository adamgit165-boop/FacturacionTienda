public class FacturacionTienda {
 //Tipos de cliente
        private static final int TIPO_ESTUDIANTE = 1;
        private static final int TIPO_JUBILADO = 2;
        //Tipos de descuentos
        private static final double DESCUENTO_ESTUDIANTE = 0.10;
        private static final double DESCUENTO_JUBILADO = 0.15;
        private static final double DESCUENTO_VIP = 0.20;

        // Gastos de envio y impuestos
        private static final double GASTOS_ENVIO = 4.95;
        private static final double IVA = 1.21;
    public static void main(String[] args) {
       
        // Prueba de funcionamiento:
        // precioBase = 100.0, unidades = 2, tipoCliente = 1 (estudiante), conEnvio = true
        double resultado = calculo(100.0, 2, TIPO_ESTUDIANTE, true);
        System.out.println("Importe total a pagar: " + resultado);
    }


    /**
     * Calcula el importe total de una compra aplicando los descuentos
     * correspondientes al tipo de cliente, los gastos de envío y el IVA.
     *
     * @param precioBase Precio unitario del producto.
     * @param cantidadUnidades Número de unidades compradas.
     * @param tipoCliente Tipo de cliente: 1 para estudiante y 2 para jubilado.
     * @param conEnvio Indica si se deben aplicar los gastos de envío.
     * @return Importe total de la compra con descuentos, envío e IVA incluidos.
     */
    public static double calculo(double precioBase, int cantidadUnidades, int tipoCliente, boolean conEnvio) {
        double subtotal = precioBase * cantidadUnidades;
        subtotal = aplicarDescuento(subtotal, tipoCliente);
        subtotal = aplicarGastos(subtotal,conEnvio);
       
        return aplicarIVA(subtotal, IVA);
       
   
    }


    public static double aplicarDescuento(double subtotal, int tipoCliente){
         // Descuento según tipo de cliente: 1 = Estudiante (10%), 2 = Jubilado (15%)
        if (tipoCliente == TIPO_ESTUDIANTE) {
            subtotal = subtotal - (subtotal * DESCUENTO_ESTUDIANTE);
        } else if (tipoCliente == TIPO_JUBILADO) {
            subtotal = subtotal - (subtotal * DESCUENTO_JUBILADO);
        } else if (tipoCliente == 3) {
         subtotal = subtotal - (subtotal * DESCUENTO_VIP);   // 20 %
}
        return subtotal;
    }


    public static double aplicarGastos(double subtotal, boolean conEnvio){
        // Recargo por gastos de envío urgente a domicilio
        if (conEnvio) {
            subtotal = subtotal + GASTOS_ENVIO;
        }

            
        return subtotal;
    }


    public static double aplicarIVA(double subtotal, double IVA){
         // Impuesto general indirecto (IVA 21%)
        double total = subtotal * IVA;


        return total;
    }
}


