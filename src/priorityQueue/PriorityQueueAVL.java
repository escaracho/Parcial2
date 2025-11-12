package priorityQueue;

import AVL.AVL;
import AVL.NodoAVL;
import java.util.Comparator;

/**
 * Implementación de PriorityQueue basada en AVL (Árbol AVL balanceado)
 * Esta implementación proporciona calificación extra según los requisitos
 * @param <K> Tipo de la clave (debe ser Comparable)
 * @param <V> Tipo del valor
 */
public class PriorityQueueAVL<K extends Comparable<K>, V> implements PriorityQueue<K, V> {

    /**
     * Clase interna que representa una entrada en el AVL
     * Implementa Comparable para poder ser almacenada en el AVL
     */
    private class AVLEntry implements Comparable<AVLEntry> {
        private K key;
        private V value;
        private long insertionOrder; // Para mantener el orden de inserción en caso de claves iguales

        public AVLEntry(K key, V value, long insertionOrder) {
            this.key = key;
            this.value = value;
            this.insertionOrder = insertionOrder;
        }

        @Override
        public int compareTo(AVLEntry other) {
            int keyComparison = this.key.compareTo(other.key);
            if (keyComparison != 0) {
                return keyComparison;
            }
            // Si las claves son iguales, usar el orden de inserción
            return Long.compare(this.insertionOrder, other.insertionOrder);
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }
    }

    private AVL<AVLEntry> avl;
    private int size;
    private long insertionCounter; // Contador para mantener el orden de inserción

    /**
     * Constructor de PriorityQueueAVL
     */
    public PriorityQueueAVL() {
        // Comparador que utiliza el método compareTo de AVLEntry
        Comparator<AVLEntry> comparator = new Comparator<AVLEntry>() {
            @Override
            public int compare(AVLEntry e1, AVLEntry e2) {
                return e1.compareTo(e2);
            }
        };
        this.avl = new AVL<>(comparator);
        this.size = 0;
        this.insertionCounter = 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Entry<K, V> min() {
        if (isEmpty()) {
            return null;
        }
        // Encontrar el mínimo en el AVL (nodo más a la izquierda)
        AVLEntry minEntry = findMin(getRootField());
        return new Entrada<>(minEntry.getKey(), minEntry.getValue());
    }

    @Override
    public void insert(K key, V value) {
        AVLEntry entry = new AVLEntry(key, value, insertionCounter++);
        avl.insert(entry);
        size++;
    }

    @Override
    public Entry<K, V> removeMin() {
        if (isEmpty()) {
            return null;
        }
        // Encontrar el mínimo
        AVLEntry minEntry = findMin(getRootField());
        Entry<K, V> result = new Entrada<>(minEntry.getKey(), minEntry.getValue());

        // Eliminar el mínimo del AVL
        avl.delete(minEntry);
        size--;

        return result;
    }

    /**
     * Encuentra el nodo mínimo en el AVL (nodo más a la izquierda)
     * @param node Nodo raíz desde donde buscar
     * @return La entrada con la clave mínima
     */
    private AVLEntry findMin(NodoAVL<AVLEntry> node) {
        if (node == null) {
            return null;
        }
        while (node.getLeft() != null) {
            node = node.getLeft();
        }
        return node.getData();
    }

    /**
     * Método auxiliar para acceder al campo root del AVL mediante reflexión
     * Esto es necesario porque el campo root es privado en la clase AVL
     * @return El nodo raíz del AVL
     */
    private NodoAVL<AVLEntry> getRootField() {
        try {
            java.lang.reflect.Field rootField = AVL.class.getDeclaredField("root");
            rootField.setAccessible(true);
            @SuppressWarnings("unchecked")
            NodoAVL<AVLEntry> root = (NodoAVL<AVLEntry>) rootField.get(avl);
            return root;
        } catch (Exception e) {
            throw new RuntimeException("Error al acceder al campo root del AVL", e);
        }
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "PriorityQueueAVL: vacía";
        }
        return "PriorityQueueAVL: " + avl.toString() + " (size: " + size + ")";
    }
}
