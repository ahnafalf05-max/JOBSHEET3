import java.util.Scanner;

public class FuelCostCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter distance from Malang to Surabaya (km): ");
        double distanceKm = scanner.nextDouble();

        
        double fuelConsumptionPerKm = 1.0 / 2.0; // 1 liter per 2 km
        double fuelPricePerLiter = 10000.0; // Rp. 10,000 per liter

        
        double totalFuelNeeded = distanceKm * fuelConsumptionPerKm;
        double totalCost = totalFuelNeeded * fuelPricePerLiter;

        
        System.out.printf("Total fuel cost for the trip: Rp. %.2f\n", totalCost);

        scanner.close();
    }
}