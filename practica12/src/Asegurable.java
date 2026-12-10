/**
 * Contrato para los elementos que cuentan con una cobertura ante siniestros
 *
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public interface Asegurable {

    /**
     * Calcula el monto cubierto por la poliza del elemento
     *
     * @return Monto de cobertura
     */
    double calcularMontoCobertura();
}
