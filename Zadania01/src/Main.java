import java.time.Year;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Zadanie 1
        System.out.println("Ania");
        System.out.println("Bartek");
        System.out.println("Kasia");

        // Zadanie 2
        String imie = "Pawel";
        int rokUrodzenia = 2009;
        double liczba = 0.66;

        // Zadanie 3
        int wiek = Year.now().getValue() - rokUrodzenia;
        System.out.println("Mam na imię " + imie + ", mam " + wiek
                + " lat i będę pisać maturę za " + liczba + " roku.");

        // Zadanie 4
        System.out.print("Podaj temperaturę na dworze w stopniach Celsjusza: ");
        double stopnie = scanner.nextDouble();
        double fahrenheit = 1.8 * stopnie + 32.0;
        System.out.println("Temperatura w stopniach Fahrenheita: " + fahrenheit);

        // Zadanie 5
        System.out.print("Podaj długość pierwszego boku trójkąta: ");
        double bok1 = scanner.nextDouble();
        System.out.print("Podaj długość drugiego boku trójkąta: ");
        double bok2 = scanner.nextDouble();
        System.out.print("Podaj długość trzeciego boku trójkąta: ");
        double bok3 = scanner.nextDouble();
        System.out.println("Obwód trójkąta: " + (bok1 + bok2 + bok3));

        // Zadanie 6
        System.out.println("Podaj trzy słowa, każde w osobnej linii:");
        String slowo1 = scanner.next();
        String slowo2 = scanner.next();
        String slowo3 = scanner.next();
        System.out.println(slowo3 + ", " + slowo2 + ", " + slowo1);

        // Zadanie 7
        System.out.print("Podaj jeden wyraz: ");
        String wyraz = scanner.next();
        System.out.println("Liczba znaków: " + wyraz.length());

        // Zadanie 8
        int x = 5;
        int y = 2;
        double wynik = (double) x / y;
        System.out.println("Wynik dzielenia: " + wynik);

        // Zadanie 9
        System.out.print("Podaj słowo do zamiany na wielkie litery: ");
        String slowoDoZmiany = scanner.next();
        System.out.println(slowoDoZmiany.toUpperCase());

        // Zadanie 10
        System.out.print("Podaj całkowity promień koła: ");
        int promien = scanner.nextInt();
        double poleKola = Math.PI * promien * promien;
        System.out.println("Pole koła: " + poleKola);
    }
}
