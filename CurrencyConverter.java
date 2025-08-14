import java.util.*;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Double> rates = Map.of("USD", 1.0, "EUR", 0.92, "INR", 83.0);
        System.out.print("Base currency (USD/EUR/INR): ");
        String base = sc.next().toUpperCase();
        System.out.print("Target currency (USD/EUR/INR): ");
        String target = sc.next().toUpperCase();
        System.out.print("Amount: ");
        double amt = sc.nextDouble();
        if (!rates.containsKey(base) || !rates.containsKey(target)) {
            System.out.println("Invalid currency!");
            return;
        }
        double converted = amt / rates.get(base) * rates.get(target);
        System.out.printf("Converted: %.2f %s%n", converted, target);
    }
}