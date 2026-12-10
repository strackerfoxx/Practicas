/**
 * Modela un envio ordinario con plazo estimado y posible descuento en sucursal
 *
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class EnvioOrdinario extends Envio {

    private int diasEstimados;
    private boolean entregaEnSucursal;

    /**
     * Construye un envio ordinario
     *
     * @param codigo Codigo del envio
     * @param pesoKg Peso del paquete
     * @param tarifaBase Tarifa fija
     * @param diasEstimados Dias estimados de entrega
     * @param entregaEnSucursal Indica si se recoge en sucursal
     */
    public EnvioOrdinario(String codigo, double pesoKg, double tarifaBase,
            int diasEstimados, boolean entregaEnSucursal) {
        super(codigo, pesoKg, tarifaBase);
        this.diasEstimados = (diasEstimados >= 1) ? diasEstimados : 1;
        this.entregaEnSucursal = entregaEnSucursal;
    }

    /** Consulta los dias estimados de entrega
     * @return Dias estimados */
    public int getDiasEstimados() {
        return this.diasEstimados;
    }

    /** Consulta la modalidad de entrega
     * @return true si se recoge en sucursal */
    public boolean isEntregaEnSucursal() {
        return this.entregaEnSucursal;
    }

    /**
     * Aplica descuento del quince por ciento cuando se recoge en sucursal
     *
     * @return Costo final del envio ordinario
     */
    @Override
    public double calcularCosto() {
        double costo = super.calcularCosto();
        if (this.entregaEnSucursal) {
            costo = costo * 0.85;
        }
        return costo;
    }

    /** @return Descripcion del envio ordinario */
    @Override
    public String toString() {
        return "[Ordinario] " + super.toString() + " | Dias estimados: "
                + this.diasEstimados + " | Recoge en sucursal: " + this.entregaEnSucursal;
    }
}
