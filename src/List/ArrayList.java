package List;

public class ArrayList<E> implements List<E> {
    private static final int DEFAULT_CAPACITY = 10;
    private E[] elements;
    private int size;
    private int index;

    @SuppressWarnings("unchecked")
    public ArrayList() {
        elements = (E[]) new Object[DEFAULT_CAPACITY];
        size = 0;
        index = 0;
    }

    @Override
    public void addFirst(E newElement) {
        if (size == elements.length) {
            resize();
        }
        // desplazar elementos a la derecha
        for (int i = size; i > 0; i--) {
            elements[i] = elements[i - 1];
        }
        elements[0] = newElement;
        size++;
    }

    @Override
    public void addLast(E newElement) {
        if (size == elements.length) {
            resize();
        }
        elements[size++] = newElement;
    }

    @Override
    public void removeFirst() throws MyException {
        if (size == 0) throw new MyException("Lista vacía");
        for (int i = 0; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[--size] = null; // limpiar referencia
    }

    @Override
    public void removeLast() throws MyException {
        if (size == 0) throw new MyException("Lista vacía");
        elements[--size] = null;
    }

    @Override
    public void remove(E element) throws MyException {
        int index = indexOf(element);
        if (index == -1) throw new MyException("Elemento no encontrado");
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[--size] = null;
    }

 // ========================
    // Métodos nuevos de cursor
    // ========================
    @Override
    public void First() {
        index = 0;
    }

    @Override
    public void advance() {
        if (index < size) {
            index++;
        }
    }

    @Override
    public E getCurrent() throws MyException {
        if (index >= size) throw new MyException("Cursor fuera de rango");
        return elements[index];
    }

    @Override
    public boolean atEnd() {
        return index == size;
    }

    @Override
    public int getSize() {
        return size;
    }
    

    private int indexOf(E element) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = elements.length * 2;
        E[] newArray = (E[]) new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            newArray[i] = elements[i];
        }
        elements = newArray;
    }
}


