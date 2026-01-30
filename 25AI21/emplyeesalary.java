import java.util.Scanner;

class EmployeeSalary {
    public static void main(String[] args) {

        Scanner arsalan = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        String empId = arsalan.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = arsalan.nextLine();

        System.out.print("Enter Monthly Basic Salary: ");
        double basic = arsalan.nextDouble();

        double hra = 0.20 * basic;
        double da = 0.10 * basic;
        double pf = 0.12 * basic;

        double grossMonthly = basic + hra + da;
        double netMonthly = grossMonthly - pf;
        double annualBasic = 12 * basic;
        double annualNet = 12 * netMonthly;

        System.out.println("\n--- Employee Salary Details ---");
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Monthly Basic Salary: " + basic);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("PF: " + pf);
        System.out.println("Gross Monthly Salary: " + grossMonthly);
        System.out.println("Net Monthly Salary: " + netMonthly);
        System.out.println("Annual Basic Salary: " + annualBasic);
        System.out.println("Annual Net Salary: " + annualNet);

        arsalan.close();
    }
}
