import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random slump_generator = new Random();
        int hemligt_tal = slump_generator.nextInt(10) + 1;

        int försök = 3;
        System.out.println("Gissa ett tal mellan 1-10");
        System.out.println("Du har 3 försök på dig att gissa rätt");
        boolean rätt = false;

        for (int i = 1; i <= försök; i++) {
            System.out.print("Försök " + i + ": ");
            int gissning = input.nextInt();

            if (gissning == hemligt_tal) {
                System.out.println("Du gissade rätt!");
                rätt = true;
                break;
            } else if (gissning < hemligt_tal) {
                System.out.println("Du gissade för lågt");
            } else {
                System.out.println("För högt");
            }
        }

        if (!rätt) {
            System.out.println("Tyvärr, du lyckades inte. Rätt tal var: " + hemligt_tal);
        }

        input.close();
    }
}
