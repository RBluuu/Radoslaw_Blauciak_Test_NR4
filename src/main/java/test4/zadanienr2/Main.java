package test4.zadanienr2;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String kurs = "C:\\Users\\Radek\\JavaPodstawy\\src\\com\\java\\course";
        Map<DayOfWeek, Integer> wynik = new HashMap<>();
        File mojFolder = new File(kurs);

        if (!mojFolder.exists() || !mojFolder.isDirectory()) {
            System.out.println("Nie istnieje.");
            return;
        }

        pracaWedlugDniTygodnia(mojFolder, wynik);

        System.out.println("Praca według dni tygodnia:");
        for (DayOfWeek dzien : DayOfWeek.values()) {
            System.out.println(dzien + ":" + wynik.getOrDefault(dzien, 0));
        }
    }

    private static void pracaWedlugDniTygodnia(File folder, Map<DayOfWeek, Integer> wynik) {
        for (File plik : folder.listFiles()) {
            if (plik.isDirectory()) {
                pracaWedlugDniTygodnia(plik, wynik);
            } else if (plik.getName().endsWith(".java")) {
                try {
                    Path path = Paths.get(plik.getAbsolutePath());
                    BasicFileAttributes attr = Files.readAttributes(path, BasicFileAttributes.class);
                    Instant czasUtworzenia = attr.creationTime().toInstant();
                    DayOfWeek dzienTygodnia = czasUtworzenia.atZone(ZoneId.systemDefault()).getDayOfWeek();

                    wynik.put(dzienTygodnia, wynik.getOrDefault(dzienTygodnia, 0) + 1);
                } catch (Exception e) {
                    System.out.println("Plik nie istnieje: " + plik.getName());
                }
            }
        }
    }

     /*
    Praca według dni tygodnia:
    MONDAY:27
    TUESDAY:20
    WEDNESDAY:67
    THURSDAY:17
    FRIDAY:3
    SATURDAY:39
    SUNDAY:120
     */
}
