public class Main {
    public static void main(String[] args) {
        System.out.println("Wiek: " + pobierzWiek());
        System.out.println("Imię: " + pobierzImie());

        wypiszDzialania(8, 3);
        System.out.println("Czy 8 jest parzyste? " + czyParzysta(8));
        System.out.println("Czy 15 dzieli się przez 3 i 5? " + czyPodzielnaPrzez3i5(15));
        System.out.println("3 do potęgi trzeciej: " + podniesDoTrzeciej(3));
        System.out.println("Pierwiastek z 25: " + pierwiastekKwadratowy(25));
        System.out.println("Czy 3, 4, 5 tworzą trójkąt prostokątny? "
                + czyTrojkatProstokatny(3, 4, 5));
        System.out.println("Ostatni znak słowa Witaj: " + ostatniZnak("Witaj"));
        System.out.println("Czy Kajak jest palindromem? " + czyPalindrom("Kajak"));
        System.out.println("Suma tablicy: " + sumaTablicy(new int[]{1, 7, 20, 100}));
        System.out.println("Liczba małych liter a: " + zliczWystapienia("Ala ma kota", 'a'));
    }

    // Zadanie 1
    public static int pobierzWiek() {
        return 17;
    }

    // Zadanie 2
    public static String pobierzImie() {
        return "Pawel";
    }

    // Zadanie 3
    public static void wypiszDzialania(double a, double b) {
        System.out.println("Suma: " + (a + b));
        System.out.println("Różnica: " + (a - b));
        System.out.println("Iloczyn: " + (a * b));
    }

    // Zadanie 4
    public static boolean czyParzysta(int liczba) {
        return liczba % 2 == 0;
    }

    // Zadanie 5
    public static boolean czyPodzielnaPrzez3i5(int liczba) {
        return liczba % 3 == 0 && liczba % 5 == 0;
    }

    // Zadanie 6
    public static double podniesDoTrzeciej(double liczba) {
        return liczba * liczba * liczba;
    }

    // Zadanie 7
    public static double pierwiastekKwadratowy(double liczba) {
        return Math.sqrt(liczba);
    }

    // Zadanie 8
    public static boolean czyTrojkatProstokatny(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) return false;
        double[] boki = {a, b, c};
        java.util.Arrays.sort(boki);
        return Math.abs(boki[0] * boki[0] + boki[1] * boki[1] - boki[2] * boki[2]) < 1e-9;
    }

    // Zadanie 9
    public static char ostatniZnak(String tekst) {
        if (tekst == null || tekst.isEmpty()) {
            throw new IllegalArgumentException("Tekst nie może być pusty.");
        }
        return tekst.charAt(tekst.length() - 1);
    }

    // Zadanie 10
    public static boolean czyPalindrom(String tekst) {
        if (tekst == null) return false;
        String normalizowanyTekst = tekst.toLowerCase(java.util.Locale.ROOT);
        for (int i = 0; i < normalizowanyTekst.length() / 2; i++) {
            if (normalizowanyTekst.charAt(i)
                    != normalizowanyTekst.charAt(normalizowanyTekst.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    // Zadanie 11
    public static int sumaTablicy(int[] liczby) {
        int suma = 0;
        for (int liczba : liczby) suma += liczba;
        return suma;
    }

    // Zadanie 12
    public static int zliczWystapienia(String tekst, char znak) {
        int licznik = 0;
        for (int i = 0; i < tekst.length(); i++) {
            if (tekst.charAt(i) == znak) licznik++;
        }
        return licznik;
    }
}
