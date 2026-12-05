public class Main {
    public static void main(String[] args) {
        System.out.println("Silnia iteracyjna 5: " + silniaIteracyjna(5));
        System.out.println("Silnia rekurencyjna 5: " + silniaRekurencyjna(5));
        System.out.println("Fibonacci iteracyjnie, n=5: " + fibonacciIteracyjnie(5));
        System.out.println("Fibonacci rekurencyjnie, n=5: " + fibonacciRekurencyjnie(5));
        System.out.println("strpos: " + strpos("Ala ma kota", 'm'));
        System.out.println("flipCase: " + flipCase("Ala ma Kota!"));
        System.out.println("strfind: " + strfind("Ala ma kota", "ma"));
        System.out.println("wordCount: " + wordCount("Ala ma\tkota"));
        System.out.println("podzielNaSlowa: " + java.util.Arrays.toString(podzielNaSlowa("Ala ma kota")));
        System.out.println("strFindAndCount: " + strFindAndCount("mama ma kota", "ma"));
    }

    // Zadanie 1
    public static long silniaIteracyjna(int n) {
        sprawdzZakresSilni(n);
        long wynik = 1;
        for (int i = 2; i <= n; i++) wynik = Math.multiplyExact(wynik, i);
        return wynik;
    }

    public static long silniaRekurencyjna(int n) {
        sprawdzZakresSilni(n);
        return n <= 1 ? 1 : Math.multiplyExact(n, silniaRekurencyjna(n - 1));
    }

    private static void sprawdzZakresSilni(int n) {
        if (n < 0 || n > 20) throw new IllegalArgumentException("Silnia long mieści się dla n od 0 do 20.");
    }

    // Zadanie 2; definicja z zadania: F(0)=1, F(1)=2.
    public static long fibonacciIteracyjnie(int n) {
        sprawdzIndeksFibonacci(n);
        if (n == 0) return 1;
        long poprzedni = 1;
        long obecny = 2;
        for (int i = 2; i <= n; i++) {
            long nastepny = Math.addExact(poprzedni, obecny);
            poprzedni = obecny;
            obecny = nastepny;
        }
        return obecny;
    }

    public static long fibonacciRekurencyjnie(int n) {
        sprawdzIndeksFibonacci(n);
        if (n == 0) return 1;
        if (n == 1) return 2;
        return Math.addExact(fibonacciRekurencyjnie(n - 2), fibonacciRekurencyjnie(n - 1));
    }

    private static void sprawdzIndeksFibonacci(int n) {
        if (n < 0 || n > 92) throw new IllegalArgumentException("Indeks musi należeć do zakresu 0-92.");
    }

    // Zadanie 3
    public static int strpos(String text, char z) {
        return text.indexOf(z);
    }

    // Zadanie 4
    public static String flipCase(String text) {
        StringBuilder wynik = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char znak = text.charAt(i);
            if (Character.isLowerCase(znak)) {
                wynik.append(Character.toUpperCase(znak));
            } else if (Character.isUpperCase(znak)) {
                wynik.append(Character.toLowerCase(znak));
            } else {
                wynik.append(znak);
            }
        }
        return wynik.toString();
    }

    // Zadanie 5
    public static int strfind(String gdzie, String co) {
        return gdzie.indexOf(co);
    }

    // Zadanie 6
    public static int wordCount(String text) {
        int liczbaSlow = 0;
        boolean wewnatrzSlowa = false;
        for (int i = 0; i < text.length(); i++) {
            if (Character.isWhitespace(text.charAt(i))) {
                wewnatrzSlowa = false;
            } else if (!wewnatrzSlowa) {
                liczbaSlow++;
                wewnatrzSlowa = true;
            }
        }
        return liczbaSlow;
    }

    // Zadanie 7
    public static String[] podzielNaSlowa(String tekst) {
        String oczyszczony = tekst.trim();
        if (oczyszczony.isEmpty()) return new String[0];
        return oczyszczony.split("\\s+");
    }

    // Zadanie 8; liczy wystąpienia niepokrywające się, zgodnie z przykładami.
    public static int strFindAndCount(String gdzie, String co) {
        if (co.isEmpty()) return 0;
        int liczbaWystapien = 0;
        int pozycja = 0;
        while ((pozycja = gdzie.indexOf(co, pozycja)) != -1) {
            liczbaWystapien++;
            pozycja += co.length();
        }
        return liczbaWystapien;
    }
}
