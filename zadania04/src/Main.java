import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Zadanie 1
        int[] parzystaTablica = {10, 20, 30, 40, 50, 60};
        int[] nieparzystaTablica = {9, 19, 29, 39, 49};
        System.out.println("Co drugi element tablicy parzystej:");
        for (int i = 0; i < parzystaTablica.length; i += 2) System.out.println(parzystaTablica[i]);
        System.out.println("Co drugi element tablicy nieparzystej:");
        for (int i = 0; i < nieparzystaTablica.length; i += 2) System.out.println(nieparzystaTablica[i]);

        // Zadanie 2
        int[] liczby = {65, 2, 18, 99, 15};
        int najwieksza = liczby[0];
        for (int liczba : liczby) if (liczba > najwieksza) najwieksza = liczba;
        System.out.println("Największa liczba: " + najwieksza);

        // Zadanie 3
        String[] teksty = {"Java", "tablice", "Programowanie"};
        for (String tekst : teksty) System.out.println(tekst.toUpperCase());

        // Zadanie 4
        String[] slowa = new String[5];
        System.out.println("Podaj pięć słów:");
        for (int i = 0; i < slowa.length; i++) slowa[i] = scanner.next();
        for (int i = slowa.length - 1; i >= 0; i--) {
            String odwroconeSlowo = new StringBuilder(slowa[i]).reverse().toString();
            System.out.print("\"" + odwroconeSlowo + "\"");
            if (i > 0) System.out.print(", ");
        }
        System.out.println();

        // Zadanie 5
        int[] doSortowania = new int[8];
        System.out.println("Podaj osiem liczb całkowitych:");
        for (int i = 0; i < doSortowania.length; i++) doSortowania[i] = scanner.nextInt();
        for (int i = 0; i < doSortowania.length - 1; i++) {
            for (int j = 0; j < doSortowania.length - 1 - i; j++) {
                if (doSortowania[j] > doSortowania[j + 1]) {
                    int tymczasowa = doSortowania[j];
                    doSortowania[j] = doSortowania[j + 1];
                    doSortowania[j + 1] = tymczasowa;
                }
            }
        }
        System.out.println("Liczby posortowane: " + Arrays.toString(doSortowania));

        // Zadanie 6
        int[] liczbyDoSilni = new int[5];
        System.out.println("Podaj pięć nieujemnych liczb całkowitych (maksymalnie 20):");
        for (int i = 0; i < liczbyDoSilni.length; i++) liczbyDoSilni[i] = scanner.nextInt();
        for (int liczba : liczbyDoSilni) {
            if (liczba < 0 || liczba > 20) {
                System.out.println("Liczba " + liczba + " jest poza zakresem 0-20.");
            } else {
                long silnia = 1;
                for (int i = 2; i <= liczba; i++) silnia *= i;
                System.out.println(liczba + "! = " + silnia);
            }
        }

        // Zadanie 7
        String[] pierwszaTablica = {"Ala", "ma", "kota"};
        String[] drugaTablica = {"Ala", "ma", "kota"};
        System.out.println("Tablice są takie same: " + Arrays.equals(pierwszaTablica, drugaTablica));

        // Zadanie 8
        int[] losowe = new int[10];
        Random random = new Random();
        int suma = 0;
        int minimum = Integer.MAX_VALUE;
        int maksimum = Integer.MIN_VALUE;
        for (int i = 0; i < losowe.length; i++) {
            losowe[i] = random.nextInt(21) - 10;
            suma += losowe[i];
            if (losowe[i] < minimum) minimum = losowe[i];
            if (losowe[i] > maksimum) maksimum = losowe[i];
        }
        double srednia = suma / (double) losowe.length;
        int mniejszeOdSredniej = 0;
        int wiekszeOdSredniej = 0;
        for (int liczba : losowe) {
            if (liczba < srednia) mniejszeOdSredniej++;
            else if (liczba > srednia) wiekszeOdSredniej++;
        }
        System.out.println("Tablica losowa: " + Arrays.toString(losowe));
        System.out.println("Minimum: " + minimum + ", maksimum: " + maksimum);
        System.out.println("Średnia: " + srednia);
        System.out.println("Mniejszych od średniej: " + mniejszeOdSredniej
                + ", większych od średniej: " + wiekszeOdSredniej);
        System.out.print("Tablica w odwrotnej kolejności: [");
        for (int i = losowe.length - 1; i >= 0; i--) {
            System.out.print(losowe[i] + (i > 0 ? ", " : ""));
        }
        System.out.println("]");

        // Zadanie 9
        int[] czestotliwosci = new int[10];
        for (int i = 0; i < 20; i++) czestotliwosci[random.nextInt(10)]++;
        System.out.println("Częstość liczb od 1 do 10 w tablicy:");
        for (int i = 0; i < czestotliwosci.length; i++) {
            System.out.println((i + 1) + ": " + czestotliwosci[i]);
        }
    }
}
