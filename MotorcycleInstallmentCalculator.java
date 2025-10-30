import java.util.Scanner;

public class MotorcycleInstallmentCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input
        System.out.print("Total motorcycle price (Rp): ");
        double totalPrice = scanner.nextDouble();

        System.out.print("Down payment (Rp): ");
        double downPayment = scanner.nextDouble();

        System.out.print("Number of months (z): ");
        int months = scanner.nextInt();

        // Constants
        double monthlyInterestRate = 0.01; // 1% per month

        // Principal
        double principal = totalPrice - downPayment;

        // Monthly installment calculation using annuity formula
        double monthlyInstallment = principal * (monthlyInterestRate * Math.pow(1 + monthlyInterestRate, months)) /
                                    (Math.pow(1 + monthlyInterestRate, months) - 1);

        // Output
        System.out.printf("Monthly installment Pak Ali must pay: Rp. %.2f\n", monthlyInstallment);

        scanner.close();
    }
}