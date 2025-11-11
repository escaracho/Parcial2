package Map;

public class LinkedMap<K, V> implements Map<K, V> {
	private Node<K, V> head;  // primer nodo
    private Node<K, V> tail;  // último nodo
    private int size;   // cantidad de elementos
    public LinkedMap(){
    	size=0;
    	head=tail=null;
    }
	public V put(K key, V value) {
        // Si ya existe la clave, actualizo valor
        Node<K,V> current = head;
        while (current != null) {
            if (current.getKey().equals(key)) {
            	V aux = current.getValue();
                current.setValue(value);
                return aux;
            }
            current = current.getNext();
        }

        // Si no existe, agrego al final
        Node<K, V> newNode = new Node<K, V>(key, value);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
        }
        size++;
        return null;
    }

    @Override
    public V get(K key) {
        Node<K, V> current = head;
        while (current != null) {
            if (current.getKey().equals(key)) {
                return current.getValue();
            }
            current = current.getNext();
        }
        return null;
    }

    @Override
    public V remove(K key) {
        Node<K, V> current = head;
        while (current != null) {
            if (current.getKey().equals(key)) {
            	V aux = current.getValue();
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
                return aux;
            }
            current = current.getNext();
        }
        return null;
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
    	Node<K,V> aux = head;
    	int i = 0;
    	while(aux!=null) {
    		salida[i]=aux.getKey();
    		aux=aux.getNext();
    		i++;
    	}
    	return salida;
    }
	public V[] values() {
		V[] salida = (V[])new Object[size];
    	Node<K,V> aux = head;
    	int i = 0;
    	while(head.getNext()!=null) {
    		salida[i]=aux.getValue();
    		i++;
    	}
    	return salida;
	}
	public Entry<K,V>[] entries(){
		Entry<K,V>[] salida = (Entry<K,V>[])new Entrada[size];
    	Node<K,V> aux = head;
    	int i = 0;
    	while(aux!=null) {
    		salida[i]=new Entrada<K,V>(aux.getKey(),aux.getValue());
    		i++;
    		aux=aux.getNext();
    	}
    	return salida;
	}
}
