/**
 * Modela una camioneta de reparto
 *
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class CamionetaReparto extends UnidadReparto implements Asegurable {

    /**
     * Construye una camioneta reutilizando la validacion de UnidadReparto
     *
     * @param claveUnidad Clave identificadora
     * @param conductor Nombre del conductor
     */
    public CamionetaReparto(String claveUnidad, String conductor) {
        super(claveUnidad, conductor);
    }

    /**
     * Calcula el costo de ruta de la camioneta
     *
     * @param km Distancia en kilometros
     * @return Cero si km no es positivo, o 80 mas 6 por kilometro
     */
    @Override
    public double calcularCostoRuta(double km) {
        if (km <= 0) {
            return 0.0;
        }
        return 80.0 + (km * 6.0);
    }

    /** @return Cobertura fija de la camioneta */
    @Override
    public double calcularMontoCobertura() {
        return 120000.0;
    }

    /** @return Ficha de la camioneta */
    @Override
    public String generarFicha() {
        return "[FICHA UNIDAD] Camioneta " + getClaveUnidad()
                + " | Conductor: " + getConductor();
    }

    /** @return Descripcion de la camioneta */
    @Override
    public String toString() {
        return "CamionetaReparto{clave=" + getClaveUnidad()
                + ", conductor=" + getConductor() + "}";
    }
}
