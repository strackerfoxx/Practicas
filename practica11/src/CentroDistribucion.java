/**
 * Administra las rutas registradas en un centro de distribucion
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class CentroDistribucion {
    private String nombre;
    private RutaReparto[] rutas;

    /**
     * Crea el centro y convierte los arreglos paralelos en objetos RutaReparto
     * @param nombre nombre del centro
     * @param claves claves de las rutas
     * @param destinos ciudades destino
     * @param cargas matriz con pesos diarios
     */
    public CentroDistribucion(String nombre, String[] claves, String[] destinos, double[][] cargas) {
        this.nombre = nombre;
        int cantidad = (cargas == null) ? 0 : cargas.length;
        rutas = new RutaReparto[cantidad];
        for (int i = 0; i < cantidad; i++) {
            if (claves != null && destinos != null && i < claves.length && i < destinos.length
                    && claves[i] != null && destinos[i] != null && cargas[i] != null) {
                rutas[i] = new RutaReparto(claves[i], destinos[i], cargas[i]);
            }
        }
    }

    /** @return nombre del centro */
    public String getNombre() {
        return nombre;
    }

    /** @return cantidad de posiciones del arreglo de rutas */
    public int getNumeroRutas() {
        return rutas.length;
    }

    /**
     * Obtiene una ruta por indice
     * @param indice posicion de la ruta
     * @return ruta o null si el indice no es valido
     */
    public RutaReparto obtenerRuta(int indice) {
        if (indice < 0 || indice >= rutas.length) {
            return null;
        }
        return rutas[indice];
    }

    /**
     * Busca una ruta por su clave
     * @param clave identificador buscado
     * @return indice de la ruta o -1
     */
    public int buscarRuta(String clave) {
        if (clave == null) {
            return -1;
        }
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null && rutas[i].getClave().equals(clave)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Suma la carga de un dia en todas las rutas
     * @param dia dia que se consulta
     * @return suma de las cargas
     */
    public double totalDia(Dia dia) {
        if (dia == null) {
            return 0.0;
        }
        double suma = 0.0;
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {
                suma += rutas[i].obtenerCarga(dia);
            }
        }
        return suma;
    }

    /** @return ruta con mayor carga semanal o null si no hay rutas validas */
    public RutaReparto rutaMayorCarga() {
        RutaReparto mayor = null;
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null && (mayor == null
                    || rutas[i].cargaTotalSemanal() > mayor.cargaTotalSemanal())) {
                mayor = rutas[i];
            }
        }
        return mayor;
    }

    /**
     * Devuelve una copia de las rutas ordenada de mayor a menor carga
     * @return nuevo arreglo ordenado sin modificar el arreglo original
     */
    public RutaReparto[] rutasOrdenadas() {
        int cantidad = 0;
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {
                cantidad++;
            }
        }
        RutaReparto[] copia = new RutaReparto[cantidad];
        int posicion = 0;
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {
                copia[posicion] = rutas[i];
                posicion++;
            }
        }

        // Ordenamiento por seleccion de mayor a menor
        for (int i = 0; i < copia.length - 1; i++) {
            int indiceMayor = i;
            for (int j = i + 1; j < copia.length; j++) {
                if (copia[j].cargaTotalSemanal() > copia[indiceMayor].cargaTotalSemanal()) {
                    indiceMayor = j;
                }
            }
            RutaReparto temporal = copia[i];
            copia[i] = copia[indiceMayor];
            copia[indiceMayor] = temporal;
        }
        return copia;
    }
}
