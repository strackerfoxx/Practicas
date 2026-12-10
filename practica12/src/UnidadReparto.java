/**
 * Representa una unidad generica de reparto mediante una clase abstracta
 *
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public abstract class UnidadReparto implements Imprimible {

    private String claveUnidad;
    private String conductor;

    /**
     * Construye una unidad validando los datos comunes
     *
     * @param claveUnidad Clave identificadora
     * @param conductor Nombre del conductor
     */
    public UnidadReparto(String claveUnidad, String conductor) {
        this.claveUnidad = (claveUnidad != null && !claveUnidad.trim().isEmpty())
                ? claveUnidad : "SIN-CLAVE";
        this.conductor = (conductor != null && !conductor.trim().isEmpty())
                ? conductor : "Sin asignar";
    }

    /** Consulta la clave identificadora de la unidad
     * @return Clave de la unidad */
    public String getClaveUnidad() {
        return this.claveUnidad;
    }

    /** Consulta el conductor asignado
     * @return Nombre del conductor */
    public String getConductor() {
        return this.conductor;
    }

    /**
     * Calcula el costo de recorrer cierta distancia
     *
     * @param km Distancia en kilometros
     * @return Costo de la ruta
     */
    public abstract double calcularCostoRuta(double km);

    /**
     * Suma el costo de ruta de todas las unidades no nulas
     *
     * @param flota Arreglo de unidades
     * @param km Distancia recorrida
     * @return Gasto total de la flota
     */
    public static double calcularGastoFlota(UnidadReparto[] flota, double km) {
        if (flota == null) {
            return 0.0;
        }
        double total = 0.0;
        for (int i = 0; i < flota.length; i++) {
            if (flota[i] != null) {
                total += flota[i].calcularCostoRuta(km);
            }
        }
        return total;
    }
}
