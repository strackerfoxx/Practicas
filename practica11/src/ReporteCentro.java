/**
 * Programa de consola para procesar pesos diarios recibidos por linea de comandos
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class ReporteCentro {

    /**
     * Procesa los argumentos y muestra un resumen de las cargas
     * @param args nombre del centro seguido de uno o mas pesos
     */
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Uso: java -cp bin ReporteCentro <nombreCentro> <peso1> [peso2 ...]");
            return;
        }

        String nombre = args[0];
        double[] cargas = new double[args.length - 1];
        try {
            for (int i = 1; i < args.length; i++) {
                cargas[i - 1] = Double.parseDouble(args[i]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: todos los pesos deben ser numeros validos");
            return;
        }

        double total = 0.0;
        for (int i = 0; i < cargas.length; i++) {
            total += cargas[i];
        }
        double promedio = AnalisisCarga.promedio(cargas);

        System.out.println("Centro: " + nombre);
        System.out.println("Dias recibidos: " + cargas.length);
        System.out.println("Carga total: " + total + " kg");
        System.out.println("Promedio diario: " + promedio + " kg");
    }
}
