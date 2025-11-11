package Dictionary;

public class ArrayDictionary<K,V> implements Dictionary<K,V> {
	private Entry<K,V[]>[] array;
	private int size;
	
	public ArrayDictionary() {
		array = (Entry<K,V[]>[])new Entrada[100];
		size = 0;
	}
	
	public V[] remove(K k) {
		int i=0;
		boolean encontreClave=false;
		while(!encontreClave && i<size) {
			if(array[i].getKey().equals(k))
				encontreClave=true;
			else
				i++;
		}
		if(!encontreClave)
			return null;
		else {
			V[] auxiliar = array[i].getValue();
			array[i] = array[size-1];
			size--;
			return auxiliar;
		}
	}
	
	public V remove(K k, V v) {
		int i=0;
		boolean encontreClave=false;
		while(!encontreClave && i<size) {
			if(array[i].getKey().equals(k))
				encontreClave=true;
			else
				i++;
		}
		if(!encontreClave)
			return null;
		else {
			V[] auxiliar = array[i].getValue();
			//tengo que quitar v si es que está
			int cantV = 0;
			for(int j=0; j<auxiliar.length;j++)
				if(auxiliar[j].equals(v))
					cantV++;
			//Si cantV es 0, v no está
			if(cantV==0)
				return null;
			//Si v son todos los elementos, borro la key
			if(cantV==auxiliar.length) {
				array[i] = array[size-1];
				size--;
				return v;
			}
			//sino creo un arreglo sin v
			else {
				V[] arraySinV = (V[]) new Object[auxiliar.length-cantV];
				int indexNuevo=0;
				for(int j=0; j<auxiliar.length;j++)
					if(!auxiliar[j].equals(v)) {
						arraySinV[indexNuevo]=auxiliar[j];
						indexNuevo++;
					}
				//Asigno el nuevo arreglo a la key
				array[i].setValue(arraySinV);
				return v;
			}
			
			
		}
	}

	
	public V[] get(K k) {
		int i=0;
		boolean encontreClave=false;
		while(!encontreClave && i<size) {
			if(array[i].getKey().equals(k))
				encontreClave=true;
			else
				i++;
		}
		if(!encontreClave)
			return null;
		else {
			return array[i].getValue();
		}
	}
	
	public void put(K k, V v) {
		int i=0;
		boolean encontreClave=false;
		while(!encontreClave && i<size) {
			if(array[i].getKey().equals(k))
				encontreClave=true;
			else
				i++;
		}
		if(!encontreClave) {
			//lleno, creo un arreglo nuevo con más elementos
			if(size==array.length)
				resize();
			//No estaba así que creo una nueva entrada con un arreglo con un sólo elemento
			V[] nuevoArray = (V[])new Object[1];
			nuevoArray[0]=v;
			Entrada<K,V[]> nuevaEntrada = new Entrada(k,nuevoArray);
			array[size] = nuevaEntrada;
			size++;
			
		}
		else {
			//ya estaba, creo un nuevo arreglo con los elementos que ya estaban y agrego uno
			V[] auxiliar = array[i].getValue();
			V[] nuevoArray = (V[])new Object[auxiliar.length+1];
			for(int x = 0; x<auxiliar.length;x++) {
				nuevoArray[x] = auxiliar[x];
			}
			nuevoArray[nuevoArray.length-1]=v;
			array[i].setValue(nuevoArray);
		}
	}
	
	public int size() {return size;}
	public boolean isEmpty(){return size==0;}
	
	public Entry<K,V[]>[] entries(){
		Entry<K,V[]>[] auxArray = (Entry<K,V[]>[])new Entrada[size];
		for(int i=0;i<size;i++)
			auxArray[i]=new Entrada(array[i].getKey(),array[i].getValue());
		return auxArray;
	}
	
	
		
	public K[] keys() {
		//me creo un arreglo auxiliar
		K[] aux = (K[])new Object[size];
		//recorro array pidiendo las claves
		for(int i=0;i<size;i++)
		//las agrego a auxiliar
			aux[i]=array[i].getKey();
		//devuelvo auxiliar
		return aux;
	}
	
	private void resize() {
        int newCapacity = array.length * 2;
        Entry<K,V[]>[] newArray = (Entry<K,V[]>[])new Entrada[newCapacity];
        for (int i = 0; i < size; i++) {
            newArray[i] = array[i];
        }
        array = newArray;
    }
}
