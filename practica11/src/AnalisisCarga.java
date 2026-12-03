/**
 * Metodos para analizar arreglos y matrices de cargas semanales
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class AnalisisCarga {

    /**
     * Calcula el promedio de un arreglo
     * @param cargas arreglo de pesos
     * @return promedio o 0.0 si no hay datos
     */
    public static double promedio(double[] cargas) {
        if (cargas == null || cargas.length == 0) {
            return 0.0;
        }
        double suma = 0.0;
        for (int i = 0; i < cargas.length; i++) {
            suma += cargas[i];
        }
        return suma / cargas.length;
    }

    /**
     * Calcula el promedio de cada fila de una matriz
     * @param cargas matriz de pesos
     * @return arreglo con promedios
     */
    public static double[] promedios(double[][] cargas) {
        if (cargas == null) {
            return new double[0];
        }
        double[] resultado = new double[cargas.length];
        for (int i = 0; i < cargas.length; i++) {
            resultado[i] = promedio(cargas[i]);
        }
        return resultado;
    }

    /**
     * Suma los pesos de una columna indicada por el dia
     * @param cargas matriz de pesos
     * @param dia dia que se desea consultar
     * @return suma de la columna
     */
    public static double totalDia(double[][] cargas, Dia dia) {
        if (cargas == null || dia == null) {
            return 0.0;
        }
        int columna = dia.ordinal();
        double suma = 0.0;
        for (int i = 0; i < cargas.length; i++) {
            if (cargas[i] != null && columna < cargas[i].length) {
                suma += cargas[i][columna];
            }
        }
        return suma;
    }

    /**
     * Busca la fila con mayor suma semanal
     * @param cargas matriz de pesos
     * @return indice de la fila con mayor carga o -1
     */
    public static int rutaMayor(double[][] cargas) {
        if (cargas == null || cargas.length == 0) {
            return -1;
        }
        int indiceMayor = -1;
        double mayor = 0.0;
        for (int i = 0; i < cargas.length; i++) {
            if (cargas[i] != null && cargas[i].length > 0) {
                double suma = 0.0;
                for (int j = 0; j < cargas[i].length; j++) {
                    suma += cargas[i][j];
                }
                if (indiceMayor == -1 || suma > mayor) {
                    mayor = suma;
                    indiceMayor = i;
                }
            }
        }
        return indiceMayor;
    }
}
