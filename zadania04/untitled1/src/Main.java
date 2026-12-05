//import java.sql.SQLOutput;
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj ciąg znaków: ");
//        String tekst = scanner.nextLine();
//
//        char ostatniZnak = tekst.charAt(tekst.length() - 1);
//        int licznik = 0;
//
//        for (int i = 0; i < tekst.length(); i++) {
//            if (tekst.charAt(i) == ostatniZnak) {
//                licznik++;
//
//            }
//        }
//        System.out.println("Ostatni znak '" + ostatniZnak + "' występuje " + licznik + " razy");
//        scanner.close();
//        }
//    }
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj ciąg znaków: ");
        String tekst = scanner.nextLine();

        String odwrocony = new StringBuilder(tekst).reverse().toString();

        System.out.println("Wynik: " + odwrocony);

        scanner.close();
    }
}

