import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sum = 0;  // summen af tallene
        int antal = 10; // vi ved, at vi skal indlæse 5 tal

        // læs 5 tal og læg dem sammen
        for (int i = 1; i <= antal; i++) {
            System.out.print("Indtast tal " + i + ": ");
            int tal = input.nextInt();
            sum += tal;
        }

        // beregn gennemsnittet (som double for decimaler)
        double gennemsnit = (double) sum / antal;

        // udskriv resultater
        System.out.println("Summen af de indtastede tal er: " + sum);
        System.out.println("Gennemsnittet af de indtastede tal er: " + gennemsnit);

        input.close();
    }
}