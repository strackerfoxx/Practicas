/**
 * Modela un envio postal base del sistema de mensajeria
 *
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class Envio implements Imprimible {

    private String codigo;
    private double pesoKg;
    private double tarifaBase;
    private boolean entregado;

    /**
     * Construye un envio pendiente de entrega y normaliza sus datos
     *
     * @param codigo Codigo del envio
     * @param pesoKg Peso del paquete en kilogramos
     * @param tarifaBase Tarifa fija del servicio
     */
    public Envio(String codigo, double pesoKg, double tarifaBase) {
        this.codigo = (codigo != null && !codigo.trim().isEmpty()) ? codigo : "SIN-CODIGO";
        this.pesoKg = (pesoKg > 0) ? pesoKg : 1.0;
        this.tarifaBase = (tarifaBase >= 0) ? tarifaBase : 0.0;
        this.entregado = false;
    }

    /** Consulta el codigo del envio
     * @return Codigo del envio */
    public String getCodigo() {
        return this.codigo;
    }

    /** Consulta el peso del envio
     * @return Peso en kilogramos */
    public double getPesoKg() {
        return this.pesoKg;
    }

    /** Consulta la tarifa base
     * @return Tarifa base del envio */
    public double getTarifaBase() {
        return this.tarifaBase;
    }

    /** Consulta el estado de entrega
     * @return true si el envio ya fue entregado */
    public boolean isEntregado() {
        return this.entregado;
    }

    /**
     * Marca el envio como entregado solamente la primera vez
     *
     * @return true si cambio de pendiente a entregado
     */
    public boolean marcarEntregado() {
        if (this.entregado) {
            return false;
        }
        this.entregado = true;
        return true;
    }

    /**
     * Calcula el costo base segun el peso del paquete
     *
     * @return Tarifa base mas doce pesos por kilogramo
     */
    public double calcularCosto() {
        return this.tarifaBase + (this.pesoKg * 12.0);
    }

    /**
     * Genera una ficha resumida del envio
     *
     * @return Ficha del envio
     */
    @Override
    public String generarFicha() {
        return "[FICHA ENVIO] " + toString();
    }

    /**
     * Devuelve la informacion principal del envio
     *
     * @return Descripcion del envio
     */
    @Override
    public String toString() {
        return "Codigo: " + this.codigo + " | Peso: " + this.pesoKg
                + " kg | Tarifa base: $" + this.tarifaBase
                + " | Entregado: " + this.entregado;
    }
}
