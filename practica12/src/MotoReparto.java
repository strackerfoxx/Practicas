/**
 * Modela una motocicleta de reparto de la flota ligera
 *
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class MotoReparto extends UnidadReparto {

    private int cilindradaCc;

    /**
     * Construye una motocicleta y valida su cilindrada minima
     *
     * @param claveUnidad Clave identificadora
     * @param conductor Nombre del conductor
     * @param cilindradaCc Cilindrada del motor
     */
    public MotoReparto(String claveUnidad, String conductor, int cilindradaCc) {
        super(claveUnidad, conductor);
        this.cilindradaCc = (cilindradaCc >= 50) ? cilindradaCc : 125;
    }

    /** Consulta la cilindrada de la moto
     * @return Cilindrada en centimetros cubicos */
    public int getCilindradaCc() {
        return this.cilindradaCc;
    }

    /**
     * Calcula el costo de ruta de la motocicleta
     *
     * @param km Distancia en kilometros
     * @return Costo por kilometro y bono si supera 15 km
     */
    @Override
    public double calcularCostoRuta(double km) {
        if (km <= 0) {
            return 0.0;
        }
        double costo = km * 3.5;
        if (km > 15.0) {
            costo += 25.0;
        }
        return costo;
    }

    /** @return Ficha de la motocicleta */
    @Override
    public String generarFicha() {
        return "[FICHA UNIDAD] Moto " + getClaveUnidad()
                + " | Conductor: " + getConductor()
                + " | Cilindrada: " + this.cilindradaCc + " cc";
    }

    /** @return Descripcion de la motocicleta */
    @Override
    public String toString() {
        return "MotoReparto{clave=" + getClaveUnidad()
                + ", conductor=" + getConductor()
                + ", cilindrada=" + this.cilindradaCc + "}";
    }
}
