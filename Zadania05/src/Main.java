import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Zadanie 1
        System.out.print("Podaj ciąg znaków: ");
        String tekst = scanner.nextLine();
        if (tekst.isEmpty()) {
            System.out.println("Ciąg jest pusty.");
        } else {
            char ostatniZnak = tekst.charAt(tekst.length() - 1);
            int liczbaWystapien = 0;
            for (int i = 0; i < tekst.length(); i++) {
                if (tekst.charAt(i) == ostatniZnak) liczbaWystapien++;
            }
            System.out.println("Ostatni znak występuje " + liczbaWystapien + " razy.");
        }

        // Zadanie 2
        System.out.print("Podaj ciąg do odwrócenia: ");
        String tekstDoOdwrocenia = scanner.nextLine();
        String odwroconyTekst = new StringBuilder(tekstDoOdwrocenia).reverse().toString();
        System.out.println("Odwrócony ciąg: " + odwroconyTekst);

        // Zadanie 3
        System.out.print("Podaj tekst zawierający liczby: ");
        String tekstZLiczbami = scanner.nextLine();
        long sumaLiczb = 0;
        long aktualnaLiczba = 0;
        boolean znalezionoCyfre = false;
        for (int i = 0; i < tekstZLiczbami.length(); i++) {
            char znak = tekstZLiczbami.charAt(i);
            if (Character.isDigit(znak)) {
                aktualnaLiczba = aktualnaLiczba * 10 + Character.digit(znak, 10);
                znalezionoCyfre = true;
            } else if (znalezionoCyfre) {
                sumaLiczb += aktualnaLiczba;
                aktualnaLiczba = 0;
                znalezionoCyfre = false;
            }
        }
        if (znalezionoCyfre) sumaLiczb += aktualnaLiczba;
        long sumaCyfrWyniku = 0;
        for (long wartosc = Math.abs(sumaLiczb); wartosc > 0; wartosc /= 10) {
            sumaCyfrWyniku += wartosc % 10;
        }
        System.out.println("Suma cyfr sumy liczb: " + sumaCyfrWyniku);

        // Zadanie 4
        System.out.print("Podaj wyrażenie do sprawdzenia nawiasów: ");
        String wyrazenie = scanner.nextLine();
        int poziomNawiasow = 0;
        boolean poprawneNawiasy = true;
        for (int i = 0; i < wyrazenie.length(); i++) {
            char znak = wyrazenie.charAt(i);
            if (znak == '(') {
                poziomNawiasow++;
            } else if (znak == ')') {
                poziomNawiasow--;
                if (poziomNawiasow < 0) {
                    poprawneNawiasy = false;
                    break;
                }
            }
        }
        if (poziomNawiasow != 0) poprawneNawiasy = false;
        System.out.println(poprawneNawiasy ? "OK" : "Błędne sparowanie nawiasów");

        // Zadanie 5
        System.out.print("Podaj łańcuch znaków do zaszyfrowania: ");
        String tekstDoZaszyfrowania = scanner.nextLine();
        System.out.print("Podaj przesunięcie: ");
        int przesuniecie = scanner.nextInt();
        int znormalizowanePrzesuniecie = Math.floorMod(przesuniecie, 26);
        StringBuilder zaszyfrowanyTekst = new StringBuilder();
        for (int i = 0; i < tekstDoZaszyfrowania.length(); i++) {
            char znak = tekstDoZaszyfrowania.charAt(i);
            if (znak >= 'a' && znak <= 'z') {
                znak = (char) ('a' + (znak - 'a' + znormalizowanePrzesuniecie) % 26);
            }
            zaszyfrowanyTekst.append(znak);
        }
        System.out.println("Zaszyfrowany tekst: " + zaszyfrowanyTekst);
    }
}
