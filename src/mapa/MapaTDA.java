package mapa;

import List.List;
import priorityQueue.PriorityQueue;

/**
 * TDA Mapa - Representa un mapa de ciudades conectadas por rutas con distancias
 * @param <E> Tipo de elemento que representa una ciudad
 */
public interface MapaTDA<E> {
    /**
     * Agrega una ciudad al mapa
     * @param ciudad La ciudad a agregar
     */
    void agregarCiudad(E ciudad);

    /**
     * Elimina una ciudad y todas sus rutas del mapa
     * @param ciudad La ciudad a eliminar
     */
    void eliminarCiudad(E ciudad);

    /**
     * Crea una ruta bidireccional entre dos ciudades con la distancia indicada
     * @param origen Ciudad de origen
     * @param destino Ciudad de destino
     * @param distancia Distancia entre las ciudades
     */
    void conectar(E origen, E destino, int distancia);

    /**
     * Genera una lista de todas las ciudades a las que se puede llegar
     * directamente desde una ciudad determinada
     * @param ciudad La ciudad desde la cual buscar conexiones
     * @return Lista de ciudades conectadas directamente
     */
    List<E> conectadas(E ciudad);

    /**
     * Devuelve las ciudades conectadas con menor distancia del mapa
     * @return Par de ciudades con la menor distancia
     */
    Par<E> masCercanas();

    /**
     * Devuelve todas las ciudades conectadas por una distancia menor o igual al parámetro
     * Se genera una cola con prioridad con clave distancia y valor el par de ciudades conectadas
     * @param distancia Distancia máxima
     * @return Cola de prioridad con las conexiones que cumplen la condición
     */
    PriorityQueue<Integer, Par<E>> conectadasPor(int distancia);

    /**
     * Imprime por pantalla cada ciudad y sus rutas directas con distancia
     */
    void mostrarMapa();
}
