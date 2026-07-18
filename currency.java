import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Exchange rates (Base: USD)
        Map<String, Double> rates = new HashMap<>();
        rates.put("USD", 1.0);
        rates.put("INR", 83.50);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.78);
        rates.put("JPY", 157.20);

        System.out.println("===== Currency Converter =====");

        System.out.print("Enter Base Currency (USD/INR/EUR/GBP/JPY): ");
        String base = sc.next().toUpperCase();

        System.out.print("Enter Target Currency (USD/INR/EUR/GBP/JPY): ");
        String target = sc.next().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        if (!rates.containsKey(base) || !rates.containsKey(target)) {
            System.out.println("Invalid Currency!");
            return;
        }

        // Convert base currency to USD
        double amountInUSD = amount / rates.get(base);

        // Convert USD to target currency
        double convertedAmount = amountInUSD * rates.get(target);

        System.out.printf("\nConverted Amount: %.2f %s = %.2f %s",
                amount, base, convertedAmount, target);

        sc.close();
    }
}