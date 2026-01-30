import java.util.Scanner;

class CGPA {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input student details
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll no: ");
        int rollNumber = sc.nextInt();

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        // Display student details
        System.out.println("\n---- Student Details ----");
        System.out.println("Name     : " + name);
        System.out.println("Roll No  : " + rollNumber);
        System.out.println("CGPA     : " + cgpa);

        sc.close();
    }
}
