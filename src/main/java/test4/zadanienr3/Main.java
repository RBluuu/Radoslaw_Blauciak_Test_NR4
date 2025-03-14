package test4.zadanienr3;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
/*
Zadanie 03:
Stworz klase MinMax<T ale nie zwykle T> ktora jako pola klasy pobiera instancje T max oraz T min
Nastepnie stworz klase MinMaxService ktora bedzie miala statyczna metode MinMax<cos tutaj> getMinAndMax(List<cos tutaj> elements) zadaniem tej metody jest
 zwracanie mina i maxa z listy w tym jednym obiekcie wg naturalnego porządku obiektu, klasa MinMax powinna byc generyczna i metody getMin oraz
  getMax powinny zwraca instancje tego co bedzie na liscie elements, czyli jak przekazemy liste stringow to getMax ma zwraca String,
   getMin tez stringa a jak damy liste osob to ma getMax zwraca osobe, itp itd.
 */
        List<Integer> listaLiczb = Arrays.asList(1, 12, 33, 99, 100, 101, 0);
        MinMax<Integer> wynikListyLiczb = MinMaxService.getMinAndMax(listaLiczb);
        System.out.println(wynikListyLiczb);

        List<String> listaOsob = Arrays.asList("Radek", "Marek", "Lukasz", "Aleksander", "Iga", null);
        MinMax<String> wynikListySlow = MinMaxService.getMinAndMax(listaOsob);
        System.out.println(wynikListySlow);

        List<Double> liczbyZmiennoprzecinkowe = Arrays.asList(2.25, 33.2, -11.4, 44.21);
        MinMax<Double> wynikLiczbZmiennoprzecinkowych = MinMaxService.getMinAndMax(liczbyZmiennoprzecinkowe);
        System.out.println(wynikLiczbZmiennoprzecinkowych);
    }
}
