# TDA Mapa - Documentación

## Descripción General

Este proyecto implementa el TDA (Tipo de Dato Abstracto) **Mapa<E>**, que representa un mapa de ciudades conectadas por rutas bidireccionales con distancias específicas.

## Estructura de Archivos

### Archivos Principales

- **`src/mapa/MapaTDA.java`**: Interfaz que define el contrato del TDA Mapa
- **`src/mapa/Mapa.java`**: Implementación concreta del TDA Mapa usando un grafo dinámico
- **`src/mapa/Par.java`**: Clase auxiliar que representa un par de ciudades conectadas
- **`src/priorityQueue/PriorityQueueAVL.java`**: Implementación de PriorityQueue basada en AVL (calificación extra)
- **`src/mapa/TestMapa.java`**: Clase de prueba que demuestra el funcionamiento del TDA

### Archivos Modificados

- **`src/AVL/AVL.java`**: Se corrigió el método `rebalance` para manejar correctamente las eliminaciones
- **`src/AVL/NodoAVL.java`**: Se agregaron métodos getters públicos para acceder a los campos desde otros paquetes

## Métodos Implementados

### 1. `agregarCiudad(E ciudad)`
Agrega una nueva ciudad al mapa.

**Complejidad**: O(1)

**Ejemplo**:
```java
mapa.agregarCiudad("Buenos Aires");
```

### 2. `eliminarCiudad(E ciudad)`
Elimina una ciudad del mapa y todas sus rutas asociadas.

**Complejidad**: O(n²) donde n es el número de ciudades

**Ejemplo**:
```java
mapa.eliminarCiudad("Rosario");
```

### 3. `conectar(E origen, E destino, int distancia)`
Crea una ruta bidireccional entre dos ciudades con la distancia especificada.

**Complejidad**: O(n) donde n es el número de ciudades

**Ejemplo**:
```java
mapa.conectar("Buenos Aires", "Córdoba", 700);
```

### 4. `conectadas(E ciudad)`
Devuelve una lista de todas las ciudades conectadas directamente desde la ciudad especificada.

**Complejidad**: O(n + m) donde n es el número de ciudades y m el número de rutas

**Retorno**: `List<E>` con las ciudades conectadas

**Ejemplo**:
```java
List<String> ciudadesConectadas = mapa.conectadas("Buenos Aires");
```

### 5. `masCercanas()`
Encuentra y devuelve el par de ciudades conectadas con la menor distancia en todo el mapa.

**Complejidad**: O(n + m) donde n es el número de ciudades y m el número de rutas

**Retorno**: `Par<E>` con las dos ciudades y su distancia

**Ejemplo**:
```java
Par<String> parMasCercano = mapa.masCercanas();
// Resultado: (La Plata <-> Buenos Aires, distancia: 56)
```

### 6. `conectadasPor(int distancia)`
Devuelve todas las parejas de ciudades conectadas por una distancia menor o igual al parámetro.
Utiliza una **PriorityQueue basada en AVL** (implementación extra para calificación adicional).

**Complejidad**: O(m log m) donde m es el número de rutas

**Retorno**: `PriorityQueue<Integer, Par<E>>` ordenada por distancia

**Ejemplo**:
```java
PriorityQueue<Integer, Par<String>> cola = mapa.conectadasPor(400);
while (!cola.isEmpty()) {
    Entry<Integer, Par<String>> entrada = cola.removeMin();
    System.out.println(entrada.getValue() + " [" + entrada.getKey() + " km]");
}
```

### 7. `mostrarMapa()`
Imprime por consola un resumen completo del mapa mostrando cada ciudad y sus rutas directas con distancias.

**Complejidad**: O(n + m)

**Ejemplo de salida**:
```
========== MAPA DE CIUDADES ==========

Ciudad: Buenos Aires
  Rutas directas:
    -> Córdoba (distancia: 700 km)
    -> Mar del Plata (distancia: 400 km)
    -> Rosario (distancia: 300 km)
    -> La Plata (distancia: 56 km)

======================================
```

## Implementación de PriorityQueueAVL (Calificación Extra)

La implementación incluye una **PriorityQueue basada en un árbol AVL balanceado**, que proporciona las siguientes garantías:

- **Inserción**: O(log n)
- **Eliminación del mínimo**: O(log n)
- **Consulta del mínimo**: O(log n)
- **Balanceo automático**: Garantiza que el árbol se mantiene balanceado

### Características Técnicas

1. **Entrada Comparable**: Se creó una clase interna `AVLEntry` que encapsula clave y valor
2. **Orden de Inserción**: Se mantiene un contador para manejar entradas con claves iguales
3. **Operaciones Eficientes**: Todas las operaciones principales son O(log n)

## Correcciones Realizadas

### AVL.java
- **Problema Original**: El método `rebalance` usaba comparación de datos en lugar de balance de altura, causando NullPointerException en eliminaciones
- **Solución**: Se modificó para usar `getBalance()` de los nodos hijos en lugar de comparar datos

### NodoAVL.java
- **Problema Original**: Los campos eran package-private, impidiendo acceso desde otros paquetes
- **Solución**: Se agregaron métodos getters públicos (`getData()`, `getLeft()`, `getRight()`, `getHeight()`)

## Ejecución del Proyecto

### Compilación
```bash
javac -d bin -sourcepath src src/mapa/TestMapa.java
```

### Ejecución
```bash
java -cp bin mapa.TestMapa
```

## Resultado de las Pruebas

La clase `TestMapa` demuestra todos los métodos implementados:

1. ✅ Agregar ciudades al mapa
2. ✅ Conectar ciudades con rutas bidireccionales
3. ✅ Mostrar el mapa completo
4. ✅ Obtener ciudades conectadas desde una ciudad específica
5. ✅ Encontrar el par de ciudades más cercanas
6. ✅ Filtrar ciudades por distancia máxima (usando PriorityQueueAVL)
7. ✅ Eliminar ciudades y verificar la integridad del mapa

## Estructura de Datos Utilizada

El TDA Mapa utiliza internamente:
- **GrafoDin<E>**: Grafo dinámico con lista de adyacencia
- **LinkedList<E>**: Para listas de ciudades conectadas
- **PriorityQueueAVL<K,V>**: Cola de prioridad implementada con AVL

## Complejidades Temporales

| Operación | Complejidad |
|-----------|-------------|
| agregarCiudad | O(1) |
| eliminarCiudad | O(n²) |
| conectar | O(n) |
| conectadas | O(n + m) |
| masCercanas | O(n + m) |
| conectadasPor | O(m log m) |
| mostrarMapa | O(n + m) |

Donde:
- **n** = número de ciudades
- **m** = número de rutas

## Autores

Implementación del TDA Mapa para Parcial 2
