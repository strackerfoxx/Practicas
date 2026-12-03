/**
 * Representa una ruta con su clave, destino y cargas diarias
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class RutaReparto {
    private String clave;
    private String destino;
    private double[] cargasDiarias;

    /**
     * Crea una ruta de reparto
     * @param clave identificador de la ruta
     * @param destino ciudad destino
     * @param cargasDiarias pesos registrados por dia
     */
    public RutaReparto(String clave, String destino, double[] cargasDiarias) {
        this.clave = clave;
        this.destino = destino;
        this.cargasDiarias = cargasDiarias;
    }

    /** @return clave de la ruta */
    public String getClave() {
        return clave;
    }

    /** @return ciudad destino */
    public String getDestino() {
        return destino;
    }

    /**
     * Obtiene el peso de un dia
     * @param dia dia que se consulta
     * @return peso o 0.0 si no existe
     */
    public double obtenerCarga(Dia dia) {
        if (dia == null || cargasDiarias == null || dia.ordinal() >= cargasDiarias.length) {
            return 0.0;
        }
        return cargasDiarias[dia.ordinal()];
    }

    /** @return suma de todas las cargas de la ruta */
    public double cargaTotalSemanal() {
        double suma = 0.0;
        if (cargasDiarias != null) {
            for (int i = 0; i < cargasDiarias.length; i++) {
                suma += cargasDiarias[i];
            }
        }
        return suma;
    }

    /** @return promedio diario de la ruta */
    public double promedioDiario() {
        return AnalisisCarga.promedio(cargasDiarias);
    }

    /** @return resumen de la ruta */
    public String toString() {
        return clave + ", destino: " + destino + ", total carga: " + cargaTotalSemanal();
    }
}
