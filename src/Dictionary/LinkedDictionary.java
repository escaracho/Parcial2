package Dictionary;
import List.LinkedList;

public class LinkedDictionary<K,V> implements Dictionary<K,V> {
	
	private Node<K, LinkedList<V>> head;  // primer nodo
    private Node<K, LinkedList<V>> tail;  // último nodo
    private int size;   // cantidad de elementos
    public LinkedDictionary(){
    	size=0;
    	head=tail=null;
    }
	public void put(K key, V value) {
        // Si ya existe la clave, actualizo valor
        Node<K,LinkedList<V>> current = head;
        boolean encontreClave=false;
        while (!encontreClave && current != null) {
            if (current.getKey().equals(key)) {
            	LinkedList<V> aux = current.getValue();
                aux.addLast(value);
                encontreClave=true;
            }
            else
            	current = current.getNext();
        }
        
        // Si no existe, agrego al final
        if(!encontreClave) {
	        LinkedList<V> listaConV = new LinkedList<V>();
	        listaConV.addFirst(value);
	        Node<K, LinkedList<V>> newNode = new Node<K, LinkedList<V>>(key, listaConV);
	        if (head == null) {
	            head = tail = newNode;
	        } else {
	            tail.setNext(newNode);
	            newNode.setPrev(tail);
	            tail = newNode;
	        }
	        size++;
        }
    }

    @Override
    public V[] get(K key) {
        Node<K, LinkedList<V>> current = head;
        boolean encontreKey=false;
        while (!encontreKey && current != null) {
            if (current.getKey().equals(key))
            	encontreKey=true;
            else
            	current = current.getNext();
        }
        //si encontré la clave
        if(encontreKey) {
        	LinkedList<V> valores = current.getValue();
        	V[] salida = (V[]) new Object[valores.getSize()];
        	valores.First();
        	int index=0;
        	while(!valores.atEnd()) {
        		salida[index]=valores.getCurrent();
        		index++;
        		valores.advance();
        	}
        	return salida;
        }
        else
        	return null;
    }

    @Override
    public V[] remove(K key) {
        Node<K, LinkedList<V>> current = head;
        while (current != null) {
            if (current.getKey().equals(key)) {
            	LinkedList<V> aux = current.getValue();
                if (current.getPrev() != null) {
                    current.getPrev().setNext(current.getNext());
                } else {
                    head = current.getNext();
                }

                if (current.getNext() != null) {
                    current.getNext().setPrev(current.getPrev());
                } else {
                    tail = current.getPrev();
                }

                size--;
                //Creo un arreglo con aux para la salida
                V[] salida = (V[]) new Object[aux.getSize()];
                aux.First();
            	int index=0;
            	while(!aux.atEnd()) {
            		salida[index]=aux.getCurrent();
            		index++;
            		aux.advance();
            	}
            	return salida;
            }
            current = current.getNext();
        }
        return null;
    }
    
    public V remove(K key, V value) {
        Node<K, LinkedList<V>> current = head;
        boolean encontreKey = false;
        while (!encontreKey && current != null) {
            if (current.getKey().equals(key))
            	encontreKey=true;
            else
            	current = current.getNext();
        }
        if(!encontreKey)
        	return null;
        else {
        	LinkedList<V> valoresKey = current.getValue();
        	valoresKey.removeAll(value);
        	return value;
        }
    }

    public boolean isEmpty() {
    	return size==0;
    }

    @Override
    public int size() {
        return size;
    }
    
    public K[] keys() {
    	K[] salida = (K[])new Object[size];
    	Node<K,LinkedList<V>> aux = head;
    	int i = 0;
    	while(aux!=null) {
    		salida[i]=aux.getKey();
    		aux=aux.getNext();
    		i++;
    	}
    	return salida;
    }
	public Entry<K,V[]>[] entries(){
		Entry<K,V[]>[] salida = (Entry<K,V[]>[])new Entrada[size];
    	Node<K,LinkedList<V>> aux = head;
    	int i = 0;
    	while(aux!=null) {
    		LinkedList<V> listaValores = aux.getValue();
    		V[] entryValues = (V[]) new Object[listaValores.getSize()];
    		listaValores.First();
        	int index=0;
        	while(!listaValores.atEnd()) {
        		entryValues[index]=listaValores.getCurrent();
        		index++;
        		listaValores.advance();
        	}
    		salida[i]=new Entrada<K,V[]>(aux.getKey(),entryValues);
    		i++;
    		aux=aux.getNext();
    	}
    	return salida;
	}

}
