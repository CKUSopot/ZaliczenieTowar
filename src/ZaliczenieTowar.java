import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/*
 * Program odczytuje nazwy towarów z pliku towary.txt,
 * następnie pobiera od użytkownika kod VAT, ilość i rabat.
 * Na tej podstawie tworzy obiekty klasy Towar,
 * sortuje je alfabetycznie i zapisuje do pliku towary_wynik.txt.
 */

public class ZaliczenieTowar {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        HashSet<String> nazwyTowarow = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader("towary.txt"))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                nazwyTowarow.add(linia);
            }
        } catch (IOException e) {
            System.err.println("Błąd odczytu pliku: " + e.getMessage());
        }

        ArrayList<Towar> towary = new ArrayList<>();

        for (String nazwa : nazwyTowarow) {
            String kodVat = wczytajKodVat("Podaj kod VAT (zw, 0, 8, 23) dla " + nazwa + ": ");
            Double ilosc = wczytajMaxDouble("Podaj ilość dla " + nazwa + ": ", 200.0);
            Double rabat = wczytajMaxDouble("Podaj rabat dla " + nazwa + ": ", 0.50);

            Towar towar = new Towar(nazwa, kodVat, ilosc, rabat);
            towary.add(towar);
        }

        Collections.sort(towary, Comparator.comparing(Towar::getNazwa));

        try (PrintWriter pw = new PrintWriter("towary_wynik.txt")) {
            for (Towar towar : towary) {
                String daneTowaru = towar.toString();
                pw.println(daneTowaru);
            }
        } catch (IOException e) {
            System.err.println("Błąd zapisu do pliku: " + e.getMessage());
        }

        System.out.println("Dane towarów zostały zapisane do pliku towary_wynik.txt.");
    }

    private static String wczytajKodVat(String zacheta) {
        String kodVat;
        do {
            System.out.print(zacheta);
            kodVat = scanner.nextLine().toLowerCase(Locale.ROOT);
            if (!kodVat.equals("zw") && !kodVat.equals("0") && !kodVat.equals("8") && !kodVat.equals("23")) {
                System.out.println("Wpisz jeden z kodów VAT: zw, 0, 8, 23.");
            }
        } while (!kodVat.equals("zw") && !kodVat.equals("0") && !kodVat.equals("8") && !kodVat.equals("23"));
        return kodVat;
    }

    private static Double wczytajMaxDouble(String zacheta, Double maksymalna) {
        Double liczba;
        do {
            liczba = wczytajLiczbeDouble(zacheta);
            if (liczba > maksymalna) {
                System.out.printf("Wartość nie może być większa od %.2f%n", maksymalna);
            }
        } while (liczba > maksymalna);
        return liczba;
    }

    private static Double wczytajLiczbeDouble(String zacheta) {
        boolean zlaLiczba;
        Double liczba = 0.0;

        do {
            System.out.print(zacheta);
            try {
                zlaLiczba = false;
                liczba = scanner.nextDouble();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Wprowadzono nieprawidłową liczbę.");
                scanner.nextLine();
                zlaLiczba = true;
            }
        } while (zlaLiczba);

        return liczba;
    }
}
