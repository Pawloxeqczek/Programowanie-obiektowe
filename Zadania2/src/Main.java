import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Zadanie 1
        System.out.print("Podaj liczbę całkowitą: ");
        int liczba = scanner.nextInt();
        if (liczba % 3 == 0) {
            System.out.println("Liczba jest podzielna przez 3.");
        } else {
            System.out.println("Liczba nie jest podzielna przez 3.");
        }

        // Zadanie 2
        System.out.print("Podaj trzy długości boków trójkąta: ");
        double bok1 = scanner.nextDouble();
        double bok2 = scanner.nextDouble();
        double bok3 = scanner.nextDouble();
        boolean moznaZbudowacTrojkat = bok1 > 0 && bok2 > 0 && bok3 > 0
                && bok1 + bok2 > bok3 && bok1 + bok3 > bok2 && bok2 + bok3 > bok1;
        System.out.println(moznaZbudowacTrojkat
                ? "Można zbudować trójkąt." : "Nie można zbudować trójkąta.");

        // Zadanie 3
        System.out.print("Podaj dwie liczby: ");
        double pierwsza = scanner.nextDouble();
        double druga = scanner.nextDouble();
        System.out.println("Większa liczba: " + Math.max(pierwsza, druga));

        // Zadanie 4
        System.out.print("Podaj trzy liczby: ");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();
        System.out.println("Największa liczba: " + Math.max(a, Math.max(b, c)));

        // Zadanie 5
        System.out.print("Podaj numer miesiąca (1-12): ");
        int numerMiesiaca = scanner.nextInt();
        switch (numerMiesiaca) {
            case 1 -> System.out.println("Styczeń");
            case 2 -> System.out.println("Luty");
            case 3 -> System.out.println("Marzec");
            case 4 -> System.out.println("Kwiecień");
            case 5 -> System.out.println("Maj");
            case 6 -> System.out.println("Czerwiec");
            case 7 -> System.out.println("Lipiec");
            case 8 -> System.out.println("Sierpień");
            case 9 -> System.out.println("Wrzesień");
            case 10 -> System.out.println("Październik");
            case 11 -> System.out.println("Listopad");
            case 12 -> System.out.println("Grudzień");
            default -> System.out.println("Nieprawidlowy numer miesiaca");
        }

        // Zadanie 6
        System.out.print("Podaj imię: ");
        String podaneImie = scanner.next();
        String mojeImie = "Pawel";
        if (podaneImie.equals(mojeImie)) {
            System.out.println("Imiona są takie same.");
        } else {
            System.out.println("Imiona są różne.");
        }

        // Zadanie 7
        System.out.print("Podaj swój wiek: ");
        int wiek = scanner.nextInt();
        boolean pelnoletni = wiek >= 18 ? true : false;
        System.out.println(pelnoletni);

        // Zadanie 8
        System.out.print("Podaj rok: ");
        int rok = scanner.nextInt();
        boolean rokPrzestepny = rok % 400 == 0 || (rok % 4 == 0 && rok % 100 != 0);
        System.out.println(rokPrzestepny ? "Rok przestępny." : "Rok nie jest przestępny.");

        // Zadanie 9
        System.out.print("Podaj wagę w kilogramach i wzrost w metrach: ");
        double waga = scanner.nextDouble();
        double wzrost = scanner.nextDouble();
        if (waga <= 0 || wzrost <= 0) {
            System.out.println("Waga i wzrost muszą być większe od zera.");
        } else {
            double bmi = waga / (wzrost * wzrost);
            System.out.printf("BMI: %.2f%n", bmi);
            if (bmi < 18.5) {
                System.out.println("niedowaga");
            } else if (bmi <= 24.9) {
                System.out.println("waga prawidłowa");
            } else {
                System.out.println("nadwaga");
            }
        }

        // Zadanie 10
        double cena;
        int liczbaRat;
        while (true) {
            System.out.print("Podaj cenę towaru (100-10000 zł): ");
            cena = scanner.nextDouble();
            if (cena >= 100 && cena <= 10000) {
                break;
            }
            System.out.println("Cena musi mieścić się w zakresie 100-10000 zł. Spróbuj ponownie.");
        }
        while (true) {
            System.out.print("Podaj liczbę rat (6-48): ");
            liczbaRat = scanner.nextInt();
            if (liczbaRat >= 6 && liczbaRat <= 48) {
                break;
            }
            System.out.println("Liczba rat musi mieścić się w zakresie 6-48. Spróbuj ponownie.");
        }
        double oprocentowanie;
        if (liczbaRat <= 12) {
            oprocentowanie = 0.025;
        } else if (liczbaRat <= 24) {
            oprocentowanie = 0.05;
        } else {
            oprocentowanie = 0.10;
        }
        double rata = cena * (1 + oprocentowanie) / liczbaRat;
        System.out.printf("Miesięczna rata: %.2f zł%n", rata);

        // Zadanie 11
        System.out.println("Kalkulator: dodawanie, odejmowanie, mnożenie i dzielenie.");
        System.out.print("Podaj pierwszą liczbę: ");
        double liczba1 = scanner.nextDouble();
        System.out.print("Podaj symbol działania (+, -, *, /): ");
        String symbol = scanner.next();
        System.out.print("Podaj drugą liczbę: ");
        double liczba2 = scanner.nextDouble();
        double wynik;
        boolean poprawneDzialanie = true;
        switch (symbol) {
            case "+" -> wynik = liczba1 + liczba2;
            case "-" -> wynik = liczba1 - liczba2;
            case "*" -> wynik = liczba1 * liczba2;
            case "/" -> {
                if (liczba2 == 0) {
                    wynik = 0;
                    poprawneDzialanie = false;
                    System.out.println("Nie można dzielić przez zero.");
                } else {
                    wynik = liczba1 / liczba2;
                }
            }
            default -> {
                wynik = 0;
                poprawneDzialanie = false;
                System.out.println("Błędny symbol działania.");
            }
        }
        if (poprawneDzialanie) {
            System.out.println("Wynik: " + wynik);
        }
    }
}
