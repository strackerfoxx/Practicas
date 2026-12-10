/**
 * Modela un envio internacional con destino y cargo de gestion aduanal
 *
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class EnvioInternacional extends Envio implements Asegurable {

    private String paisDestino;
    private double cargoAduanal;
    private boolean seguroInternacional;

    /**
     * Construye un envio internacional
     *
     * @param codigo Codigo del envio
     * @param pesoKg Peso del paquete
     * @param tarifaBase Tarifa fija
     * @param paisDestino Pais al que se envia
     * @param cargoAduanal Cargo de gestion aduanal
     * @param seguroInternacional Indica si incluye cobertura internacional
     */
    public EnvioInternacional(String codigo, double pesoKg, double tarifaBase,
            String paisDestino, double cargoAduanal, boolean seguroInternacional) {
        super(codigo, pesoKg, tarifaBase);
        this.paisDestino = (paisDestino != null && !paisDestino.trim().isEmpty())
                ? paisDestino : "Destino no especificado";
        this.cargoAduanal = (cargoAduanal >= 0) ? cargoAduanal : 0.0;
        this.seguroInternacional = seguroInternacional;
    }

    /** Consulta el pais destino
     * @return Pais destino */
    public String getPaisDestino() {
        return this.paisDestino;
    }

    /** Consulta el cargo aduanal
     * @return Cargo aduanal */
    public double getCargoAduanal() {
        return this.cargoAduanal;
    }

    /** @return Costo base mas gestion aduanal */
    @Override
    public double calcularCosto() {
        double costo = super.calcularCosto() + this.cargoAduanal;
        if (this.seguroInternacional) {
            costo += 45.0;
        }
        return costo;
    }

    /** @return Cobertura internacional de 10000 si esta contratada */
    @Override
    public double calcularMontoCobertura() {
        return this.seguroInternacional ? 10000.0 : 0.0;
    }

    /** @return Ficha del envio internacional */
    @Override
    public String generarFicha() {
        return "[FICHA INTERNACIONAL] " + toString();
    }

    /** @return Descripcion del envio internacional */
    @Override
    public String toString() {
        return "[Internacional] " + super.toString() + " | Destino: " + this.paisDestino
                + " | Cargo aduanal: $" + this.cargoAduanal
                + " | Seguro: " + this.seguroInternacional;
    }
}
