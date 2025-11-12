package mapa;

import grafo.GrafoDin;
import grafo.NodoVertice;
import grafo.NodoArista;
import List.List;
import List.LinkedList;
import priorityQueue.PriorityQueue;
import priorityQueue.PriorityQueueAVL;

/**
 * Implementación del TDA Mapa usando un grafo dinámico internamente
 * Representa un mapa de ciudades conectadas por rutas con distancias
 * @param <E> Tipo de elemento que representa una ciudad
 */
public class Mapa<E> implements MapaTDA<E> {

    private GrafoDin<E> grafo;

    /**
     * Constructor del Mapa
     */
    public Mapa() {
        this.grafo = new GrafoDin<E>();
    }

    @Override
    public void agregarCiudad(E ciudad) {
        grafo.agregarVertice(ciudad);
    }

    @Override
    public void eliminarCiudad(E ciudad) {
        grafo.eliminarVertice(ciudad);
    }

    @Override
    public void conectar(E origen, E destino, int distancia) {
        // Crear ruta bidireccional
        grafo.agregarArista(origen, destino, distancia);
        grafo.agregarArista(destino, origen, distancia);
    }

    @Override
    public List<E> conectadas(E ciudad) {
        List<E> ciudadesConectadas = new LinkedList<E>();

        // Obtener el nodo vértice correspondiente a la ciudad
        NodoVertice<E> nodo = obtenerNodoVertice(ciudad);

        if (nodo == null) {
            return ciudadesConectadas; // Retorna lista vacía si la ciudad no existe
        }

        // Recorrer las aristas del nodo
        NodoArista<E> arista = nodo.getAristas();
        while (arista != null) {
            ciudadesConectadas.addLast(arista.getVerticeDestino().getVertice());
            arista = arista.getSigArista();
        }

        return ciudadesConectadas;
    }

    @Override
    public Par<E> masCercanas() {
        E[] vertices = grafo.vertices();

        if (vertices.length < 2) {
            return null; // No hay suficientes ciudades para formar un par
        }

        Par<E> parMasCercano = null;
        int distanciaMinima = Integer.MAX_VALUE;

        // Recorrer todos los pares de ciudades
        for (int i = 0; i < vertices.length; i++) {
            E ciudad1 = vertices[i];
            NodoVertice<E> nodo1 = obtenerNodoVertice(ciudad1);

            if (nodo1 != null) {
                NodoArista<E> arista = nodo1.getAristas();

                while (arista != null) {
                    E ciudad2 = arista.getVerticeDestino().getVertice();
                    int distancia = arista.getPeso();

                    // Solo considerar cada par una vez (evitar duplicados)
                    // Comparamos usando el índice para asegurar que cada par se procesa solo una vez
                    if (distancia < distanciaMinima && esPosterior(ciudad2, ciudad1, vertices)) {
                        distanciaMinima = distancia;
                        parMasCercano = new Par<E>(ciudad1, ciudad2, distancia);
                    }

                    arista = arista.getSigArista();
                }
            }
        }

        return parMasCercano;
    }

    @Override
    public PriorityQueue<Integer, Par<E>> conectadasPor(int distancia) {
        // Usar PriorityQueueAVL para obtener calificación extra
        PriorityQueue<Integer, Par<E>> colaPrioridad = new PriorityQueueAVL<Integer, Par<E>>();

        E[] vertices = grafo.vertices();

        // Recorrer todos los pares de ciudades conectadas
        for (int i = 0; i < vertices.length; i++) {
            E ciudad1 = vertices[i];
            NodoVertice<E> nodo1 = obtenerNodoVertice(ciudad1);

            if (nodo1 != null) {
                NodoArista<E> arista = nodo1.getAristas();

                while (arista != null) {
                    E ciudad2 = arista.getVerticeDestino().getVertice();
                    int dist = arista.getPeso();

                    // Solo agregar si la distancia es menor o igual al parámetro
                    // y evitar duplicados
                    if (dist <= distancia && esPosterior(ciudad2, ciudad1, vertices)) {
                        Par<E> par = new Par<E>(ciudad1, ciudad2, dist);
                        colaPrioridad.insert(dist, par);
                    }

                    arista = arista.getSigArista();
                }
            }
        }

        return colaPrioridad;
    }

    @Override
    public void mostrarMapa() {
        E[] vertices = grafo.vertices();

        System.out.println("========== MAPA DE CIUDADES ==========");

        if (vertices.length == 0) {
            System.out.println("El mapa está vacío (no hay ciudades)");
            return;
        }

        for (E ciudad : vertices) {
            System.out.println("\nCiudad: " + ciudad);

            NodoVertice<E> nodo = obtenerNodoVertice(ciudad);
            NodoArista<E> arista = nodo.getAristas();

            if (arista == null) {
                System.out.println("  Sin rutas directas");
            } else {
                System.out.println("  Rutas directas:");
                while (arista != null) {
                    E ciudadDestino = arista.getVerticeDestino().getVertice();
                    int dist = arista.getPeso();
                    System.out.println("    -> " + ciudadDestino + " (distancia: " + dist + " km)");
                    arista = arista.getSigArista();
                }
            }
        }

        System.out.println("\n======================================");
    }

    /**
     * Método auxiliar para obtener el NodoVertice correspondiente a una ciudad
     * Usa reflexión para acceder al campo privado 'origen' del GrafoDin
     * @param ciudad La ciudad a buscar
     * @return El NodoVertice correspondiente o null si no existe
     */
    private NodoVertice<E> obtenerNodoVertice(E ciudad) {
        try {
            java.lang.reflect.Field origenField = GrafoDin.class.getDeclaredField("origen");
            origenField.setAccessible(true);

            @SuppressWarnings("unchecked")
            NodoVertice<E> origen = (NodoVertice<E>) origenField.get(grafo);

            NodoVertice<E> aux = origen;
            while (aux != null && !aux.getVertice().equals(ciudad)) {
                aux = aux.getSigVertice();
            }

            return aux;
        } catch (Exception e) {
            throw new RuntimeException("Error al acceder a los nodos del grafo", e);
        }
    }

    /**
     * Método auxiliar para determinar si ciudad2 aparece después que ciudad1 en el array
     * Esto ayuda a evitar procesar el mismo par de ciudades dos veces
     * @param ciudad1 Primera ciudad
     * @param ciudad2 Segunda ciudad
     * @param vertices Array de vértices
     * @return true si ciudad1 aparece antes que ciudad2 en el array
     */
    private boolean esPosterior(E ciudad1, E ciudad2, E[] vertices) {
        int indice1 = -1;
        int indice2 = -1;

        for (int i = 0; i < vertices.length; i++) {
            if (vertices[i].equals(ciudad1)) {
                indice1 = i;
            }
            if (vertices[i].equals(ciudad2)) {
                indice2 = i;
            }
        }

        return indice1 > indice2;
    }
}
