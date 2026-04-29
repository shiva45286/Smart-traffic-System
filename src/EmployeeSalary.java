import java.util.Scanner;

public class EmployeeSalary{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        double tax = 0;


        if (salary < 0) {
            System.out.println("Invalid Salary");
            return;
        }

        if (salary < 30000) {
            tax = 0;
        } else if (salary <= 70000) {
            tax = salary * 0.10;
        } else {
            tax = salary * 0.20;
        }

        double netSalary = salary - tax;

        System.out.println("\n--- Salary Details ---");
        System.out.println("Gross Salary: " + salary);
        System.out.println("Tax Deducted: " + tax);
        System.out.println("Net Salary: " + netSalary);

        sc.close();
    }
}