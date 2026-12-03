/**
 * Pruebas de las clases del centro de distribucion
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class PruebaDistribucion {
    private static int pruebasExitosas = 0;
    private static int totalPruebas = 0;

    /**
     * Ejecuta las pruebas de la practica y una prueba personalizada
     * @param args argumentos de consola
     */
    public static void main(String[] args) {
        System.out.println("PRACTICA 11 - CENTRO DE DISTRIBUCION\n");
        double[][] cargas = {
            {10.5, 12.0, 14.5, 11.5, 13.5},
            {20.5, 18.0, 22.5, 19.5, 21.5},
            {8.5, 9.0, 10.5, 11.5, 12.5}
        };

        System.out.println("PARTE 1: ANALISIS DE CARGAS");
        verificar("Promedio Ruta-1", Math.abs(AnalisisCarga.promedio(cargas[1]) - 20.4) < 1e-9, "");
        verificar("Promedio Ruta-0", Math.abs(AnalisisCarga.promedio(cargas[0]) - 12.4) < 1e-9, "");
        verificar("Promedio de null y arreglo vacio", AnalisisCarga.promedio(null) == 0.0
                && AnalisisCarga.promedio(new double[0]) == 0.0, "");
        double[] promedios = AnalisisCarga.promedios(cargas);
        verificar("Promedios de todas las rutas", promedios.length == 3
                && Math.abs(promedios[0] - 12.4) < 1e-9
                && Math.abs(promedios[1] - 20.4) < 1e-9
                && Math.abs(promedios[2] - 10.4) < 1e-9, "");
        verificar("Total del martes y miercoles", AnalisisCarga.totalDia(cargas, Dia.MARTES) == 39.0
                && AnalisisCarga.totalDia(cargas, Dia.MIERCOLES) == 47.5, "");
        verificar("Total con dia o matriz null", AnalisisCarga.totalDia(cargas, null) == 0.0
                && AnalisisCarga.totalDia(null, Dia.LUNES) == 0.0, "");
        verificar("Ruta con mayor carga y matriz null", AnalisisCarga.rutaMayor(cargas) == 1
                && AnalisisCarga.rutaMayor(null) == -1, "");

        System.out.println("\nPARTE 2: RUTAS Y CENTRO");
        RutaReparto ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]);
        verificar("Clave y destino", ruta0.getClave().equals("Ruta-0")
                && ruta0.getDestino().equals("Monterrey"), "");
        verificar("Consulta de peso por dia", ruta0.obtenerCarga(Dia.LUNES) == 10.5
                && ruta0.obtenerCarga(Dia.MIERCOLES) == 14.5
                && ruta0.obtenerCarga(null) == 0.0, "");
        verificar("Carga total semanal", ruta0.cargaTotalSemanal() == 62.0, "");
        verificar("Promedio diario", Math.abs(ruta0.promedioDiario() - 12.4) < 1e-9, "");
        verificar("toString contiene datos", ruta0.toString().contains("Ruta-0")
                && ruta0.toString().contains("Monterrey")
                && ruta0.toString().contains("62.0"), "");

        String[] claves = {"Ruta-0", "Ruta-1", "Ruta-2"};
        String[] destinos = {"Monterrey", "Guadalajara", "Oaxaca"};
        CentroDistribucion centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas);
        verificar("Cantidad de rutas y destino de Ruta-1", centro.getNumeroRutas() == 3
                && centro.obtenerRuta(1).getDestino().equals("Guadalajara"), "");
        verificar("Indices fuera de rango", centro.obtenerRuta(10) == null
                && centro.obtenerRuta(-1) == null, "");
        verificar("Busqueda por clave", centro.buscarRuta("Ruta-1") == 1
                && centro.buscarRuta("Ruta-9") == -1, "");
        verificar("Total por dia desde objetos", centro.totalDia(Dia.MARTES) == 39.0
                && centro.totalDia(Dia.MIERCOLES) == 47.5, "");
        verificar("Ruta con mayor carga desde objetos", centro.rutaMayorCarga().getClave().equals("Ruta-1"), "");

        System.out.println("\nPARTE 4: RETO DE ORDENAMIENTO");
        RutaReparto[] ordenadas = centro.rutasOrdenadas();
        verificar("Orden descendente sin posiciones null", ordenadas.length == 3
                && ordenadas[0].getClave().equals("Ruta-1")
                && ordenadas[1].getClave().equals("Ruta-0")
                && ordenadas[2].getClave().equals("Ruta-2"), "");
        verificar("El arreglo original conserva su orden", centro.obtenerRuta(0).getClave().equals("Ruta-0")
                && centro.obtenerRuta(1).getClave().equals("Ruta-1")
                && centro.obtenerRuta(2).getClave().equals("Ruta-2"), "");

        System.out.println("\nPRUEBA PERSONALIZADA");
        double[][] cargasPropias = {
            {15.0, 18.0, 12.0, 20.0, 17.0},
            {8.0, 11.0, 14.0, 10.0, 13.0}
        };
        String[] clavesPropias = {"M-01", "M-02"};
        String[] destinosPropios = {"Puebla", "Queretaro"};
        CentroDistribucion munoz = new CentroDistribucion("Munoz", clavesPropias, destinosPropios, cargasPropias);
        System.out.println("Centro: " + munoz.getNombre());
        System.out.println("Total del lunes: " + munoz.totalDia(Dia.LUNES) + " kg");
        RutaReparto[] rankingPropio = munoz.rutasOrdenadas();
        for (int i = 0; i < rankingPropio.length; i++) {
            System.out.println((i + 1) + ". " + rankingPropio[i]);
        }
        verificar("Prueba personalizada con dos rutas", munoz.getNumeroRutas() == 2
                && munoz.rutasOrdenadas().length == 2, "");

        System.out.println("\nRESUMEN: " + pruebasExitosas + " de " + totalPruebas + " pruebas exitosas");
    }

    /**
     * Verifica una condicion y muestra su resultado
     * @param descripcion nombre de la prueba
     * @param condicion resultado esperado
     * @param detalle texto adicional si falla
     */
    private static void verificar(String descripcion, boolean condicion, String detalle) {
        totalPruebas++;
        if (condicion) {
            pruebasExitosas++;
            System.out.println("[OK] " + descripcion);
        } else {
            System.out.println("[FALLO] " + descripcion + (detalle.isEmpty() ? "" : " -> " + detalle));
        }
    }
}
