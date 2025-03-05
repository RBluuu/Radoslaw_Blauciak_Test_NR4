package test4.zadanienr1;

import java.io.IOException;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {


    /*
    1.Stworzyc klase szafa i ubranie
    -klasa szafa musi miec ubranie i kryterium
    2.stworzyc klase ubranie
    -musi miec nazwe, rozmiar, cene
    3.w klasie szafa musi byc metoda dodawanie
    4.iteruje po wszystkich ubraniach w szafie
    5.metoda ma zwrocic najwieksze ubranie lub najdrozsze zaleznie od kryterium
    6.metoda ma ustalic kryterium sortowania
    7.zapisanie do pliku i odczyt z pliku


    Zadanie 01:
    Stworz klase Szafa, do ktorej mozesz dodawac roznego rodzaju ubrania (koszule, jeasnsy, majtki itp)
    kazde ubranie ma nazwe, rozmiar, cene,

    ma dzialac taki kod:
    Szafa szafa = new Szafa(...);
    szafa.dodajUbranie(...);
    szafa.dodajUbranie(u1, u2);
    szafa.dodajUbranie(u1, u2, u3); // mozna podac dowolna ilosc ubran w metodzie dodawania.

    for(Ubranie u : szafa){ iteruje po wszystkich ubraniach w szafie }

    Ubranie najwieksze = Collections.max(szafa.getUbrania()); // ma zwrocic najwieksze ubranie
    Ubranie.ustalKryteriumSortowania(Kryterium.WARTOSC);
    Ubranie najdrozsze = Collections.max(szafa.getUbrania()) // teraz po zmianie kryterium sotowania ma zwrocic najdrozsze ubranie.

    Stworz mozliwosc zapisania zawartosci szafy do pliku, oraz mozliwosc wczytania jej zawartosci z pliku.

    Uwaga: nie wolno uzywac zadnych kolekcji ani tablic do rozwiazania zadania(!) [za wyjatkiem metody .getUbrania()]
     */

        String plik = "src/main/java/test4/zadanienr1/szafa.txt";

        Ubranie u1 = new Ubranie("Kurtka", 42, 800);
        Ubranie u2 = new Ubranie("Rekawiczki", 34, 79);
        Ubranie u3 = new Ubranie("Bluza", 42, 249);
        Ubranie u4 = new Ubranie("Sukienka", 38, 139);
        Ubranie u5 = new Ubranie("Spodnie", 44, 119);
        Ubranie u6 = new Ubranie("Szalik", 50, 99);
        Ubranie u7 = new Ubranie("Buty", 46, 290);
        Ubranie u8 = new Ubranie("Czapka", 49, 40);
        Ubranie u9 = new Ubranie("Skarpety", 46,25);
        Ubranie u10 = new Ubranie("Podkoszulek", 38,27);

        Szafa szafa = new Szafa();
        System.out.println("Szafa przed odaniem ubran: " + szafa);
        System.out.println();
        szafa.dodajeUbranieDoSzafy(u1);
        System.out.println("Po dodaniu 1 ubrania: " + szafa);
        System.out.println();
        szafa.dodajeUbranieDoSzafy(u2,u3);
        System.out.println("Po dodaniu 2 ubran: " + szafa);
        System.out.println();
        szafa.dodajeUbranieDoSzafy(u4,u5,u6);
        System.out.println("Po dodaniu 4 ubran: " + szafa);
        System.out.println();
        szafa.dodajeUbranieDoSzafy(u7,u8,u9,u10);
        System.out.println("Szafa po dodaniu wszystkich ubran: " + szafa);
        System.out.println();

        System.out.println("to zadanie");
        for (Ubranie u : szafa) {
            System.out.println(u);
        }
        System.out.println();

        Ubranie najwieksze = Collections.max(szafa.getUbrania());
        System.out.println("Najwieksze ubranie: " + najwieksze);
        System.out.println();

        Ubranie.kryteriumSortowaniaElementow(Kryterium.WARTOSC);
        Ubranie najdrozsze = Collections.max(szafa.getUbrania());
        System.out.println("Najdrozsze ubranie: " + najdrozsze);
        System.out.println();

        try {
            szafa.zapiszDoPliku("szafa.txt");
            System.out.println("Zapisano plik.");
        } catch (IOException e) {
            System.out.println("Cos poszlo nie tak:  " + e.getMessage());
        }
        System.out.println();

        try {
            Szafa.wczytajZPliku("szafa.txt");
            System.out.println("Wczytany plik:");
            for (Ubranie u : szafa) {
                System.out.println(u);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Cos poszlo nie tak: " + e.getMessage());
        }
    }
}
