# Practica 12

En esta practica trabaje con herencia, polimorfismo, clases abstractas e interfaces

La idea fue separar lo que tienen en comun los envios y las unidades de reparto, y dejar que cada tipo implemente su propio comportamiento

## Datos de entrega

- Nombre: Alexis Eduardo Muñoz Trujillo
- Numero de cuenta: pendiente de agregar
- Trabajo: individual

## Como compilar y ejecutar

Desde la carpeta `practica12`

```bash
javac -d bin src/*.java
java -cp bin PruebaMensajeria
javadoc -d doc -author -version src/*.java
```

## Evidencia de las pruebas

Se ejecutaron todas las pruebas y pasaron correctamente

```text
==============================================================
 PRACTICA 12 - PRUEBAS DE MENSAJERIA Y FLOTA
==============================================================

>>> ENVIO
[OK] Normaliza peso y tarifa
[OK] Costo base normalizado == 12.0
[OK] Costo base normal == 60.0
[OK] Inicia pendiente
[OK] Primera entrega devuelve true
[OK] Segunda entrega devuelve false
[OK] toString incluye codigo

>>> ENVIO ORDINARIO
[OK] Descuento en sucursal == 85.0
[OK] Dias estimados minimo == 1
[OK] Costo a domicilio == 100.0
[OK] toString inicia con Ordinario

>>> ENVIO EXPRESS
[OK] Express sin seguro == 150.0
[OK] Permite asegurar paquete de 5 kg
[OK] Permite desactivar seguro
[OK] Rechaza seguro arriba de 25 kg
[OK] toString inicia con Express

>>> ENVIO INTERNACIONAL
[OK] Conserva el pais destino
[OK] Calcula costo con aduana y seguro == 251.0
[OK] Cobertura internacional activa == 10000
[OK] Normaliza cargo aduanal negativo

>>> CENTRO MENSAJERIA
[OK] Total inicial == 685.0
[OK] Asegura solo un express elegible
[OK] Total despues de asegurar == 715.0
[OK] No asegura express entregado
[OK] Acepta EnvioInternacional en arreglo Envio[]

>>> FLOTA DE REPARTO
[OK] Camioneta 20 km == 200 y km negativo == 0
[OK] Valida cilindrada minima de moto
[OK] Moto 10 km == 35 y 20 km == 95
[OK] Gasto de flota 20 km == 295

>>> INTERFAZ IMPRIMIBLE
Fichas de Sucursal Norte
[FICHA ENVIO] [Ordinario] Codigo: ORD-10 | Peso: 5.0 kg | Tarifa base: $40.0 | Entregado: false | Dias estimados: 4 | Recoge en sucursal: true
[FICHA ENVIO] [Express] Codigo: EXP-10 | Peso: 5.0 kg | Tarifa base: $40.0 | Entregado: false | Seguro fragil: false
[FICHA UNIDAD] Camioneta CAM-10 | Conductor: Luis Mora
[FICHA UNIDAD] Moto MOT-10 | Conductor: Ana Ruiz | Cilindrada: 150 cc
[OK] Imprime cuatro elementos no nulos
[OK] Envios y moto generan fichas

>>> INTERFAZ ASEGURABLE
[OK] Arreglo Asegurable acepta express y camioneta
[OK] Internacional tiene cobertura propia

==============================================================
 RESUMEN: 33 de 33 pruebas exitosas
==============================================================
```

## Experimento con la clase abstracta

En `PruebaMensajeria.java`, dentro de `probarFlotaReparto()`, probe esta instruccion

```java
UnidadReparto unidad = new UnidadReparto("UNI-01", "Conductor");
```

El error fue de compilacion, no de ejecucion, porque no se puede crear directamente un objeto de una clase abstracta

El compilador mostro este mensaje

```text
src/PruebaMensajeria.java:145: error: UnidadReparto is abstract; cannot be instantiated
        UnidadReparto unidad = new UnidadReparto("UNI-01", "Conductor");
                               ^
1 error
```

Despues deje la instruccion comentada para que el proyecto compile normalmente

## Preguntas y decisiones

### Parte 1.2 - Envio

**a)** La segunda llamada a `marcarEntregado()` esta en la linea 54 de `PruebaMensajeria.java`, la primera llamada esta justo arriba en la linea 53

**b)** Se revisa que devuelva `false` porque el envio ya estaba marcado como entregado, asi evitamos que una segunda recepcion vuelva a cambiar el estado o se registre dos veces

### Parte 1.3 - EnvioOrdinario

**a)** La propuesta `getTarifaBase() * 0.85` devolveria **34.0** para `e1`, porque la tarifa base es 40

**b)** El error se detecta en las lineas 63 y 64 de `PruebaMensajeria.java`, donde se espera que el costo sea 85.0

**c)** No podria coincidir para un envio valido, porque el peso siempre es mayor que cero y el costo real tambien incluye los 12 pesos por kilo, asi que usar solamente la tarifa base siempre deja el resultado mas bajo

### Parte 1.4 - EnvioExpress

**a)** El paquete que pesa mas de 25 kg se intenta asegurar en las lineas 87 y 88 de `PruebaMensajeria.java`

**b)** Revisar el booleano permite saber si la solicitud fue rechazada, y revisar el costo confirma que tampoco se agrego el cargo de 30 pesos del seguro

### Parte 1.5 - EnvioInternacional

Hice que `EnvioInternacional` heredara de `Envio` porque comparte codigo, peso, tarifa, estado de entrega y el costo base

Agregue el pais de destino, un cargo aduanal y un seguro internacional opcional

Si el pais llega vacio o null se guarda como `Destino no especificado`, si el cargo aduanal es negativo se cambia a cero y cuando el seguro esta activo se agregan 45 pesos al costo

Tambien implemente `Asegurable`, con una cobertura de 10000 cuando el seguro internacional esta activo y de cero cuando no lo esta

### Parte 2.2 - CentroMensajeria

**a)** Seria un error de ejecucion, especificamente un `ClassCastException`, porque el arreglo tambien puede tener envios ordinarios y otros tipos que no son express

**b)** Fallaria desde el primer elemento del arreglo de prueba, en el indice 0, porque ahi esta `e1`, que es un `EnvioOrdinario`

**c)** En `calcularTotalEnvios()` no hace falta convertir el objeto porque todos los elementos son de tipo `Envio` y esa clase ya declara `calcularCosto()`. Java ejecuta la version correspondiente al tipo real del objeto gracias al polimorfismo

### Parte 3.3 - UnidadReparto

**a)** La declare abstracta porque una unidad generica no representa un vehiculo concreto y no tiene una sola forma de calcular el costo de una ruta. Si fuera concreta se podrian crear unidades sin especificar si son camionetas o motos y no tendriamos una regla clara para calcular su gasto

**b)** El error fue de compilacion y el mensaje exacto aparece en el experimento de arriba. La instruccion se quedo comentada en `PruebaMensajeria.java`, dentro de `probarFlotaReparto()`

### Parte 4.1 - Imprimible

**a)** Se pueden guardar envios ordinarios, express e internacionales, ademas de camionetas y motos. Los envios heredan la interfaz desde `Envio` y los vehiculos la heredan desde `UnidadReparto`

**b)** Se prueba en `probarImprimibles()`, en las lineas 160 a 168 de `PruebaMensajeria.java`, donde se crea el arreglo `Imprimible[]` y se comprueba que se impriman los cuatro objetos no nulos

**c)** No compilaria porque `calcularCosto()` no forma parte de `Imprimible`, esa interfaz solamente garantiza que exista `generarFicha()`. Aunque algunos objetos sean envios, el compilador solo permite llamar los metodos declarados en el tipo de la referencia

## Comentarios

Lo que mas me ayudo fue separar las responsabilidades entre las clases base y las subclases

Tambien quedo mas claro el uso de `instanceof` cuando necesito tratar de forma especial solo a los envios express, mientras que para calcular el total puedo usar directamente el metodo heredado y dejar que Java aplique el polimorfismo

La practica incluye las dos interfaces, `Imprimible` y `Asegurable`, y una prueba donde se mezclan objetos distintos en arreglos del tipo de cada interfaz
