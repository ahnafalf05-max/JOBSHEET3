
import java.util.Scanner;

public class CSPTMajuTerus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int basicSalary;
        double transportAllowace = 600000, mealAllowace = 400000;
        double bonus, totalSalary;
        System.out.print("Enter the basic salary (Rp): ");
        basicSalary = input.nextInt();
        bonus = 0.05 * basicSalary;
        totalSalary = basicSalary + transportAllowace + mealAllowace + bonus - (0.1 * basicSalary);
        System.out.println("\n--- Salary Details ---"); 
        System.out.println("Basic Salary        : Rp " + basicSalary); 
        System.out.println("Transport Allowance : Rp " + transportAllowace); 
        System.out.println("Meal Allowance : Rp " + mealAllowace); 
        System.out.println("Performance Bonus   : Rp " + bonus); 
        System.out.println("Total Salary   : Rp " + totalSalary);
        
    
    }
}
