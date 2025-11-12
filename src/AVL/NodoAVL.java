package AVL;

public class NodoAVL<E> {
    E data;
    NodoAVL<E> left, right;
    int height;

    public NodoAVL(E data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.height = 1;
    }

    public E getData() {
        return data;
    }

    public NodoAVL<E> getLeft() {
        return left;
    }

    public NodoAVL<E> getRight() {
        return right;
    }

    public int getHeight() {
        return height;
    }
}
