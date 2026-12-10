/**
 * Modela un envio urgente con despacho prioritario y seguro para contenido fragil
 *
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class EnvioExpress extends Envio implements Asegurable {

    private boolean seguroFragil;

    /**
     * Construye un envio express sin seguro contratado
     *
     * @param codigo Codigo del envio
     * @param pesoKg Peso del paquete
     * @param tarifaBase Tarifa fija
     */
    public EnvioExpress(String codigo, double pesoKg, double tarifaBase) {
        super(codigo, pesoKg, tarifaBase);
        this.seguroFragil = false;
    }

    /**
     * Activa o desactiva el seguro, que solo puede contratarse hasta 25 kg
     *
     * @param activar Estado solicitado para el seguro
     * @return true si la solicitud pudo aplicarse
     */
    public boolean activarSeguroFragil(boolean activar) {
        if (activar && getPesoKg() > 25.0) {
            return false;
        }
        this.seguroFragil = activar;
        return true;
    }

    /** Consulta si el seguro fragil esta activo
     * @return true si el seguro esta activo */
    public boolean isSeguroFragil() {
        return this.seguroFragil;
    }

    /** @return Costo base mas despacho prioritario y seguro si aplica */
    @Override
    public double calcularCosto() {
        double costo = super.calcularCosto() + 50.0;
        if (this.seguroFragil) {
            costo += 30.0;
        }
        return costo;
    }

    /** @return Monto cubierto por el seguro fragil */
    @Override
    public double calcularMontoCobertura() {
        return this.seguroFragil ? 5000.0 : 0.0;
    }

    /** @return Descripcion del envio express */
    @Override
    public String toString() {
        return "[Express] " + super.toString() + " | Seguro fragil: " + this.seguroFragil;
    }
}
