package test4.zadanienr1;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class Szafa implements Iterable<Ubranie> {
    private Ubranie ubranie;
    private Szafa next;
    private Node<Ubranie> pierwszeUbranie;
    private int wielkosc = 0;

    public Szafa() {
        this.ubranie = null;
        this.next = null;
    }

    public void dodajeUbranieDoSzafy(Ubranie... elementGarderoby) {
        for (Ubranie ubranie : elementGarderoby) {
            Node<Ubranie> noweUbranie = new Node<>(ubranie);
            if (pierwszeUbranie == null) {
                pierwszeUbranie = noweUbranie;
            } else {
                Node<Ubranie> bierzaceUbranie = pierwszeUbranie;
                while (bierzaceUbranie.nastepnyElement != null) {
                    bierzaceUbranie = bierzaceUbranie.nastepnyElement;
                }
                bierzaceUbranie.nastepnyElement = noweUbranie;
            }
            wielkosc++;
        }
    }

    public List<Ubranie> getUbrania() {
        List<Ubranie> lista = new ArrayList<>();
        Node<Ubranie> biezace = pierwszeUbranie;
        while (biezace != null) {
            lista.add(biezace.element);
            biezace = biezace.nastepnyElement;
        }
        return lista;
    }

    @Override
    public Iterator<Ubranie> iterator() {
        return new Iterator<Ubranie>() {
            private Node<Ubranie> current = pierwszeUbranie;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public Ubranie next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("Koniec szafy ;)");
                }
                Ubranie ubranie = current.element;
                current = current.nastepnyElement;
                return ubranie;
            }
        };
    }

    public void zapiszDoPliku(String nazwaPliku) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nazwaPliku))) {
            oos.writeObject(ubranie);
        }
    }

    public static void wczytajZPliku(String nazwaPliku) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nazwaPliku))) {
            ois.readObject();
        }
    }

    @Override
    public String toString() {
        return "Szafa{" +
                "pierwszeUbranie=" + pierwszeUbranie +
                ", wielkosc=" + wielkosc +
                '}';
    }
}
