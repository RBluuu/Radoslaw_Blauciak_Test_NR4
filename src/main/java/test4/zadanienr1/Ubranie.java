package test4.zadanienr1;
import java.io.Serializable;

public class Ubranie implements Comparable<Ubranie>, Serializable{
    private static final long serialVersionUID = 5162710183389028792L;
    private String nazwa;
    private int rozmiar;
    private int cena;
    private static Kryterium kryterium = Kryterium.ROZMIAR;

    public Ubranie(String nazwa, int rozmiar, int cena) {
        this.nazwa = nazwa;
        this.rozmiar = rozmiar;
        this.cena = cena;
    }

    public static void kryteriumSortowaniaElementow(Kryterium rodzajKryterium) {
        kryterium = rodzajKryterium;
    }

    @Override
    public int compareTo(Ubranie inne) {
        switch (kryterium) {
            case ROZMIAR:
                return Integer.compare(this.rozmiar, inne.rozmiar);
            case WARTOSC:
                return Double.compare(this.cena, inne.cena);
            default:
                throw new IllegalStateException("Nieprawidlowe kryterium");
        }
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public int getRozmiar() {
        return rozmiar;
    }

    public void setRozmiar(int rozmiar) {
        this.rozmiar = rozmiar;
    }

    public int getCena() {
        return cena;
    }

    public void setCena(int cena) {
        this.cena = cena;
    }

    @Override
    public String toString() {
        return "Ubranie{" +
                "nazwa='" + nazwa + '\'' +
                ", rozmiar=" + rozmiar +
                ", cena=" + cena +
                '}';
    }
}
