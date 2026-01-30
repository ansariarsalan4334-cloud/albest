import java.util.Scanner;

class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount in rupees: ");
        double rupees = sc.nextDouble();

        double rate = 83.0; // update this value when needed
        double dollars = rupees / rate;

        System.out.printf("Amount in dollars: $%.2f%n", dollars);

        sc.close();
    }
}
