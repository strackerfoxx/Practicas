/**
 * Modela una sucursal que administra envios e imprime fichas
 *
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class CentroMensajeria {

    private String nombreSucursal;
    private Envio[] envios;

    /**
     * Construye un centro con su lote de envios
     *
     * @param nombreSucursal Nombre de la sucursal
     * @param envios Arreglo de envios registrados
     */
    public CentroMensajeria(String nombreSucursal, Envio[] envios) {
        this.nombreSucursal = (nombreSucursal != null && !nombreSucursal.trim().isEmpty())
                ? nombreSucursal : "Sucursal sin nombre";
        this.envios = (envios != null) ? envios : new Envio[0];
    }

    /** Consulta el nombre de la sucursal
     * @return Nombre de la sucursal */
    public String getNombreSucursal() {
        return this.nombreSucursal;
    }

    /** Calcula el total cobrado en el corte
     * @return Suma de los costos de los envios activos */
    public double calcularTotalEnvios() {
        double total = 0.0;
        for (int i = 0; i < this.envios.length; i++) {
            if (this.envios[i] != null) {
                total += this.envios[i].calcularCosto();
            }
        }
        return total;
    }

    /**
     * Activa seguro en envios express pendientes y elegibles
     *
     * @return Cantidad de seguros activados
     */
    public int asegurarExpressPendientes() {
        int asegurados = 0;
        for (int i = 0; i < this.envios.length; i++) {
            if (this.envios[i] instanceof EnvioExpress) {
                EnvioExpress express = (EnvioExpress) this.envios[i];
                if (!express.isEntregado() && express.activarSeguroFragil(true)) {
                    asegurados++;
                }
            }
        }
        return asegurados;
    }

    /**
     * Imprime las fichas de todos los elementos imprimibles no nulos
     *
     * @param elementos Arreglo de objetos que implementan Imprimible
     * @return Numero de fichas impresas
     */
    public int imprimirFichas(Imprimible[] elementos) {
        System.out.println("Fichas de " + this.nombreSucursal);
        if (elementos == null) {
            return 0;
        }
        int impresas = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null) {
                System.out.println(elementos[i].generarFicha());
                impresas++;
            }
        }
        return impresas;
    }
}
