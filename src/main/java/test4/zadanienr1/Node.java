package test4.zadanienr1;

public class Node<E> {
    E element;
    Node<E> nastepnyElement;
    Node(E element) {
        this.element = element;
        this.nastepnyElement = null;
    }

    @Override
    public String toString() {
        return element +
                ", nastepnyElement=" + nastepnyElement +
                '}';
    }
}
