import java.util.Scanner;

public class ZadatakFaktorijele {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Molimo unesite cijeli broj između 0 i 12:");
            try {
                int uneseniBroj = Integer.parseInt(sc.nextLine());

                if (uneseniBroj < 0 || uneseniBroj > 12) {
                    System.err.println("Broj mora biti između 0 i 12! Pokušajte ponovo.");
                } else {
                    System.out.println(izracunajFaktorijelu(uneseniBroj));
                    break;  // Unos je valjan -> Izračunava se faktorijela i izlaz iz petlje
                }
            } catch (NumberFormatException e) {
                System.err.println("Greška pri unosu broja!Molimo unesite broj:" + e.getMessage());
            }

        }
    }


    public static int izracunajFaktorijelu(int uneseniBroj) {
        int rezultat = 1;
        for (int i = 2; i <= uneseniBroj; i++) {
            rezultat *= i;
        }
        return rezultat;

    }


}
