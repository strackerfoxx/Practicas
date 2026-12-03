# Practica 11 - Centro de distribucion

## Datos
- Nombre: Alexis Eduardo Muñoz Trujillo

## De que trata
La practica consiste en organizar las cargas de varias rutas y sacar algunos datos como promedios, totales y la ruta que mas peso mueve

Primero hice metodos para trabajar con arreglos y matrices y despues pase esa informacion a objetos para que cada ruta guardara su clave, destino y cargas

Tambien agregue un programa que recibe los datos desde la terminal y un metodo para ordenar las rutas sin cambiar el orden que tiene guardado el centro

## Como compilar y ejecutar

Desde la carpeta practica11

```bash
javac -d bin src/*.java
java -cp bin PruebaDistribucion
java -cp bin ReporteCentro
java -cp bin ReporteCentro Norte 12.0 15.5 14.0 18.5 15.0
java -cp bin ReporteCentro "Centro Sur" 39.5 39.0 47.5 42.5 47.5
javadoc -d doc -author -version src/*.java
```

## Evidencia

### Pruebas

```text
PRACTICA 11 - CENTRO DE DISTRIBUCION

PARTE 1: ANALISIS DE CARGAS
[OK] Promedio Ruta-1
[OK] Promedio Ruta-0
[OK] Promedio de null y arreglo vacio
[OK] Promedios de todas las rutas
[OK] Total del martes y miercoles
[OK] Total con dia o matriz null
[OK] Ruta con mayor carga y matriz null

PARTE 2: RUTAS Y CENTRO
[OK] Clave y destino
[OK] Consulta de peso por dia
[OK] Carga total semanal
[OK] Promedio diario
[OK] toString contiene datos
[OK] Cantidad de rutas y destino de Ruta-1
[OK] Indices fuera de rango
[OK] Busqueda por clave
[OK] Total por dia desde objetos
[OK] Ruta con mayor carga desde objetos

PARTE 4: RETO DE ORDENAMIENTO
[OK] Orden descendente sin posiciones null
[OK] El arreglo original conserva su orden

PRUEBA PERSONALIZADA
Centro: Munoz
Total del lunes: 23.0 kg
1. M-01, destino: Puebla, total carga: 82.0
2. M-02, destino: Queretaro, total carga: 56.0
[OK] Prueba personalizada con dos rutas

RESUMEN: 20 de 20 pruebas exitosas
```

### Reporte sin argumentos

```text
Uso: java -cp bin ReporteCentro <nombreCentro> <peso1> [peso2 ...]
```

### Centro Norte

```text
Centro: Norte
Dias recibidos: 5
Carga total: 75.0 kg
Promedio diario: 15.0 kg
```

### Centro Sur

```text
Centro: Centro Sur
Dias recibidos: 5
Carga total: 216.0 kg
Promedio diario: 43.2 kg
```

## Preguntas de reflexion

**1. Por que los promedios por ruta se pueden calcular con un metodo para arreglos pero el total de un dia necesita otro ciclo**

Porque cada fila de la matriz es un arreglo independiente y puedo mandar esa fila al metodo promedio. Para sumar un dia necesito recorrer todas las filas y tomar la misma columna de cada una

**2. La busqueda distingue entre Ruta-0 y ruta-0 y que pasaria usando ==**

Si, use equals para comparar el contenido de las cadenas y por eso distingue las mayusculas de las minusculas. Si usara == estaria comparando si las dos variables apuntan al mismo objeto y no necesariamente si tienen el mismo texto

**3. Que pasa al poner comillas en Centro Sur y por que no reviso args == null**

Las comillas hacen que Centro Sur llegue como un solo argumento dentro de args[0]. Sin comillas Java lo separaria en dos argumentos. No reviso args == null porque Java siempre crea el arreglo args al iniciar main, aunque puede llegar vacio

**4. Fue necesario crear un objeto AnalisisCarga dentro de RutaReparto o CentroDistribucion**

No fue necesario porque los metodos de AnalisisCarga son static y se pueden llamar usando el nombre de la clase. Asi evite crear objetos que no guardan informacion propia y reutilice el metodo promedio directamente

## Comentarios
Lo que mas me costo fue pasar de la matriz a los objetos y despues ordenar las rutas sin modificar el arreglo original. Para eso hice una copia con las rutas validas y aplique ordenamiento por seleccion de mayor a menor
