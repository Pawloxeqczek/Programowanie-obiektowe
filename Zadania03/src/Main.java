import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Zadanie 1
        System.out.print("Podaj dodatnią liczbę całkowitą: ");
        int n1 = scanner.nextInt();
        if (n1 <= 0) {
            System.out.println("Liczba musi być dodatnia.");
        } else {
            for (int i = 1; i <= n1; i += 2) {
                System.out.print(i + (i + 2 <= n1 ? ", " : ""));
            }
            System.out.println();
        }

        // Zadanie 2
        System.out.print("Podaj dodatnią liczbę całkowitą n: ");
        int n2 = scanner.nextInt();
        if (n2 <= 0) {
            System.out.println("Liczba musi być dodatnia.");
        } else {
            for (long potega = 1; potega <= n2; potega *= 2) {
                System.out.println(potega);
            }
        }

        // Zadanie 3
        System.out.println("Podawaj liczby; 0 kończy wprowadzanie:");
        int liczba;
        long suma = 0;
        while ((liczba = scanner.nextInt()) != 0) {
            suma += liczba;
        }
        System.out.println("Suma podanych liczb: " + suma);

        // Zadanie 4
        System.out.println("Podawaj liczby całkowite; 0 kończy wprowadzanie:");
        int min = 0;
        int max = 0;
        int licznik = 0;
        long sumaLiczb = 0;
        while ((liczba = scanner.nextInt()) != 0) {
            if (licznik == 0) {
                min = liczba;
                max = liczba;
            } else {
                if (liczba < min) min = liczba;
                if (liczba > max) max = liczba;
            }
            sumaLiczb += liczba;
            licznik++;
        }
        if (licznik == 0) {
            System.out.println("Nie podano żadnych liczb.");
        } else {
            System.out.println("Suma najmniejszej i największej liczby: " + ((long) min + max));
            System.out.println("Średnia arytmetyczna: " + (sumaLiczb / (double) licznik));
        }

        // Zadanie 5
        int wylosowana = ThreadLocalRandom.current().nextInt(1, 101);
        System.out.println("Zgadnij liczbę z zakresu 1-100:");
        int strzal;
        do {
            strzal = scanner.nextInt();
            if (strzal > wylosowana) {
                System.out.println("Podałeś za dużą wartość");
            } else if (strzal < wylosowana) {
                System.out.println("Podałeś za małą wartość");
            } else {
                System.out.println("Gratulacje");
            }
        } while (strzal != wylosowana);

        // Zadanie 6
        System.out.print("Podaj znak wypełnienia: ");
        char znak = scanner.next().charAt(0);
        System.out.print("Podaj x, y, a, b (lewy górny róg, szerokość, wysokość): ");
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        if (x < 1 || y < 1 || a < 1 || b < 1) {
            System.out.println("Współrzędne i wymiary muszą być dodatnie.");
        } else {
            for (int wiersz = 1; wiersz < y; wiersz++) System.out.println();
            for (int wiersz = 0; wiersz < b; wiersz++) {
                for (int spacja = 1; spacja < x; spacja++) System.out.print(" ");
                for (int kolumna = 0; kolumna < a; kolumna++) System.out.print(znak);
                System.out.println();
            }
        }

        // Zadanie 7
        System.out.print("Podaj wysokość choinki: ");
        int wysokosc = scanner.nextInt();
        if (wysokosc <= 0) {
            System.out.println("Wysokość musi być dodatnia.");
        } else {
            for (int wiersz = 1; wiersz <= wysokosc; wiersz++) {
                for (int spacja = 0; spacja < wysokosc - wiersz; spacja++) System.out.print(" ");
                for (int gwiazdka = 0; gwiazdka < 2 * wiersz - 1; gwiazdka++) System.out.print("*");
                System.out.println();
            }
        }

        // Zadanie 8
        System.out.print("Podaj nieujemną liczbę całkowitą do obliczenia silni: ");
        int nSilni = scanner.nextInt();
        if (nSilni < 0 || nSilni > 20) {
            System.out.println("Podaj liczbę z zakresu 0-20.");
        } else {
            long silnia = 1;
            for (int i = 2; i <= nSilni; i++) silnia *= i;
            System.out.println("Silnia: " + silnia);
        }

        // Zadanie 9
        System.out.print("Podaj słowo: ");
        String slowo = scanner.next();
        boolean palindrom = true;
        for (int i = 0; i < slowo.length() / 2; i++) {
            if (slowo.charAt(i) != slowo.charAt(slowo.length() - 1 - i)) {
                palindrom = false;
                break;
            }
        }
        System.out.println(palindrom ? "To jest palindrom." : "To nie jest palindrom.");

        // Zadanie 10
        petlaGlowna:
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0) continue;
            for (int j = 1; j <= 10; j++) {
                if (j > i) continue petlaGlowna;
                System.out.println(j);
            }
        }
    }
}
