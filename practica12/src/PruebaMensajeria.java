/**
 * Pruebas de la practica 12 sobre envios, herencia, polimorfismo e interfaces
 *
 * @author Alexis Eduardo Muñoz Trujillo
 * @version 1.1
 */
public class PruebaMensajeria {

    /** Crea el objeto de pruebas */
    public PruebaMensajeria() {
    }

    private static int pruebasExitosas = 0;
    private static int totalPruebas = 0;

    /**
     * Ejecuta todas las pruebas del sistema
     *
     * @param args Argumentos de consola
     */
    public static void main(String[] args) {
        System.out.println("==============================================================");
        System.out.println(" PRACTICA 12 - PRUEBAS DE MENSAJERIA Y FLOTA");
        System.out.println("==============================================================");

        probarEnvio();
        probarEnvioOrdinario();
        probarEnvioExpress();
        probarEnvioInternacional();
        probarCentroMensajeria();
        probarFlotaReparto();
        probarImprimibles();
        probarAsegurables();

        System.out.println("\n==============================================================");
        System.out.println(" RESUMEN: " + pruebasExitosas + " de " + totalPruebas + " pruebas exitosas");
        System.out.println("==============================================================");
    }

    private static void probarEnvio() {
        System.out.println("\n>>> ENVIO");
        Envio env0 = new Envio("ENV-00", -3.0, -10.0);
        verificar("Normaliza peso y tarifa", env0.getPesoKg() == 1.0 && env0.getTarifaBase() == 0.0,
                "peso=" + env0.getPesoKg() + ", tarifa=" + env0.getTarifaBase());
        verificar("Costo base normalizado == 12.0", Math.abs(env0.calcularCosto() - 12.0) < 1e-9,
                "costo=" + env0.calcularCosto());

        Envio env1 = new Envio("ENV-01", 2.5, 30.0);
        verificar("Costo base normal == 60.0", Math.abs(env1.calcularCosto() - 60.0) < 1e-9,
                "costo=" + env1.calcularCosto());
        verificar("Inicia pendiente", !env1.isEntregado(), "entregado=" + env1.isEntregado());

        boolean primeraEntrega = env1.marcarEntregado();
        boolean segundaEntrega = env1.marcarEntregado();
        verificar("Primera entrega devuelve true", primeraEntrega && env1.isEntregado(), "");
        verificar("Segunda entrega devuelve false", !segundaEntrega && env1.isEntregado(), "");
        verificar("toString incluye codigo", env1.toString().contains("ENV-01"), env1.toString());
    }

    private static void probarEnvioOrdinario() {
        System.out.println("\n>>> ENVIO ORDINARIO");
        EnvioOrdinario e1 = new EnvioOrdinario("ORD-01", 5.0, 40.0, 4, true);
        verificar("Descuento en sucursal == 85.0", Math.abs(e1.calcularCosto() - 85.0) < 1e-9,
                "costo=" + e1.calcularCosto());

        EnvioOrdinario e2 = new EnvioOrdinario("ORD-02", 5.0, 40.0, 0, false);
        verificar("Dias estimados minimo == 1", e2.getDiasEstimados() == 1, "dias=" + e2.getDiasEstimados());
        verificar("Costo a domicilio == 100.0", Math.abs(e2.calcularCosto() - 100.0) < 1e-9,
                "costo=" + e2.calcularCosto());
        verificar("toString inicia con Ordinario", e1.toString().startsWith("[Ordinario]"), e1.toString());
    }

    private static void probarEnvioExpress() {
        System.out.println("\n>>> ENVIO EXPRESS");
        EnvioExpress x1 = new EnvioExpress("EXP-01", 5.0, 40.0);
        verificar("Express sin seguro == 150.0", Math.abs(x1.calcularCosto() - 150.0) < 1e-9,
                "costo=" + x1.calcularCosto());

        boolean activado = x1.activarSeguroFragil(true);
        verificar("Permite asegurar paquete de 5 kg", activado && x1.isSeguroFragil()
                && Math.abs(x1.calcularCosto() - 180.0) < 1e-9, "costo=" + x1.calcularCosto());

        boolean desactivado = x1.activarSeguroFragil(false);
        verificar("Permite desactivar seguro", desactivado && !x1.isSeguroFragil()
                && Math.abs(x1.calcularCosto() - 150.0) < 1e-9, "costo=" + x1.calcularCosto());

        EnvioExpress x2 = new EnvioExpress("EXP-02", 30.0, 40.0);
        boolean seguroPesado = x2.activarSeguroFragil(true);
        verificar("Rechaza seguro arriba de 25 kg", !seguroPesado && !x2.isSeguroFragil()
                && Math.abs(x2.calcularCosto() - 450.0) < 1e-9, "costo=" + x2.calcularCosto());
        verificar("toString inicia con Express", x1.toString().startsWith("[Express]"), x1.toString());
    }

    private static void probarEnvioInternacional() {
        System.out.println("\n>>> ENVIO INTERNACIONAL");
        EnvioInternacional internacional = new EnvioInternacional(
                "INT-01", 3.0, 50.0, "Canada", 120.0, true);
        verificar("Conserva el pais destino", internacional.getPaisDestino().equals("Canada"),
                internacional.getPaisDestino());
        verificar("Calcula costo con aduana y seguro == 251.0",
                Math.abs(internacional.calcularCosto() - 251.0) < 1e-9,
                "costo=" + internacional.calcularCosto());
        verificar("Cobertura internacional activa == 10000",
                internacional.calcularMontoCobertura() == 10000.0, "");
        verificar("Normaliza cargo aduanal negativo",
                new EnvioInternacional("INT-02", 2.0, 10.0, "Chile", -5.0, false)
                        .getCargoAduanal() == 0.0, "");
    }

    private static void probarCentroMensajeria() {
        System.out.println("\n>>> CENTRO MENSAJERIA");
        EnvioOrdinario e1 = new EnvioOrdinario("ORD-01", 5.0, 40.0, 4, true);
        EnvioExpress x1 = new EnvioExpress("EXP-01", 5.0, 40.0);
        EnvioExpress x2 = new EnvioExpress("EXP-02", 30.0, 40.0);
        Envio[] lote = {e1, x1, null, x2};
        CentroMensajeria centro = new CentroMensajeria("Sucursal Centro", lote);

        verificar("Total inicial == 685.0", Math.abs(centro.calcularTotalEnvios() - 685.0) < 1e-9,
                "total=" + centro.calcularTotalEnvios());
        int asegurados = centro.asegurarExpressPendientes();
        verificar("Asegura solo un express elegible", asegurados == 1, "asegurados=" + asegurados);
        verificar("Total despues de asegurar == 715.0",
                Math.abs(centro.calcularTotalEnvios() - 715.0) < 1e-9,
                "total=" + centro.calcularTotalEnvios());

        EnvioExpress entregado = new EnvioExpress("EXP-03", 5.0, 40.0);
        entregado.marcarEntregado();
        CentroMensajeria otro = new CentroMensajeria("Sucursal Sur", new Envio[]{entregado});
        verificar("No asegura express entregado", otro.asegurarExpressPendientes() == 0, "");

        EnvioInternacional intl = new EnvioInternacional("INT-03", 2.0, 20.0, "Peru", 30.0, false);
        CentroMensajeria centroIntl = new CentroMensajeria("Sucursal Internacional", new Envio[]{intl});
        verificar("Acepta EnvioInternacional en arreglo Envio[]",
                Math.abs(centroIntl.calcularTotalEnvios() - 74.0) < 1e-9,
                "total=" + centroIntl.calcularTotalEnvios());
    }

    private static void probarFlotaReparto() {
        System.out.println("\n>>> FLOTA DE REPARTO");
        CamionetaReparto camioneta = new CamionetaReparto("CAM-07", "Luis Mora");
        MotoReparto moto = new MotoReparto("MOT-03", "Ana Ruiz", 150);
        MotoReparto motoChica = new MotoReparto("MOT-04", "Pedro Paz", 20);

        // Experimento solicitado: al quitar los comentarios, javac marca error porque UnidadReparto es abstracta
        // UnidadReparto unidad = new UnidadReparto("UNI-01", "Conductor");

        verificar("Camioneta 20 km == 200 y km negativo == 0",
                camioneta.calcularCostoRuta(20.0) == 200.0 && camioneta.calcularCostoRuta(-5.0) == 0.0, "");
        verificar("Valida cilindrada minima de moto", motoChica.getCilindradaCc() == 125, "");
        verificar("Moto 10 km == 35 y 20 km == 95",
                moto.calcularCostoRuta(10.0) == 35.0 && moto.calcularCostoRuta(20.0) == 95.0, "");

        UnidadReparto[] flota = {camioneta, null, moto};
        verificar("Gasto de flota 20 km == 295",
                Math.abs(UnidadReparto.calcularGastoFlota(flota, 20.0) - 295.0) < 1e-9, "");
    }

    private static void probarImprimibles() {
        System.out.println("\n>>> INTERFAZ IMPRIMIBLE");
        EnvioOrdinario ordinario = new EnvioOrdinario("ORD-10", 5.0, 40.0, 4, true);
        EnvioExpress express = new EnvioExpress("EXP-10", 5.0, 40.0);
        CamionetaReparto camioneta = new CamionetaReparto("CAM-10", "Luis Mora");
        MotoReparto moto = new MotoReparto("MOT-10", "Ana Ruiz", 150);

        Imprimible[] elementos = {ordinario, express, null, camioneta, moto};
        CentroMensajeria centro = new CentroMensajeria("Sucursal Norte", new Envio[0]);
        int impresas = centro.imprimirFichas(elementos);
        verificar("Imprime cuatro elementos no nulos", impresas == 4, "impresas=" + impresas);
        verificar("Envios y moto generan fichas",
                !ordinario.generarFicha().isEmpty() && !express.generarFicha().isEmpty()
                        && !moto.generarFicha().isEmpty(), "");
    }

    private static void probarAsegurables() {
        System.out.println("\n>>> INTERFAZ ASEGURABLE");
        EnvioExpress express = new EnvioExpress("EXP-20", 4.0, 20.0);
        express.activarSeguroFragil(true);
        CamionetaReparto camioneta = new CamionetaReparto("CAM-20", "Luis Mora");
        EnvioInternacional internacional = new EnvioInternacional(
                "INT-20", 2.0, 10.0, "Argentina", 40.0, true);

        Asegurable[] asegurables = {express, camioneta, internacional};
        verificar("Arreglo Asegurable acepta express y camioneta",
                asegurables[0].calcularMontoCobertura() == 5000.0
                        && asegurables[1].calcularMontoCobertura() == 120000.0, "");
        verificar("Internacional tiene cobertura propia",
                asegurables[2].calcularMontoCobertura() == 10000.0, "");
    }

    /**
     * Imprime el resultado de una prueba
     *
     * @param descripcion Texto de la prueba
     * @param condicion Resultado esperado
     * @param detalle Dato adicional si falla
     */
    private static void verificar(String descripcion, boolean condicion, String detalle) {
        totalPruebas++;
        if (condicion) {
            pruebasExitosas++;
            System.out.println("[OK] " + descripcion);
        } else {
            System.out.println("[FALLO] " + descripcion + " -> " + detalle);
        }
    }
}
