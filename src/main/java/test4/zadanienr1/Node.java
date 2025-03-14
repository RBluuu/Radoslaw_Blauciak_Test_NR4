package test4.zadanienr1;

import java.io.Serializable;

public class Node<T> implements Serializable {
    T element;
    Node<T> nastepnyElement;
    Node(T element) {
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
