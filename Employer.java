import java.util.Scanner;

class Employee {
    int eNo;
    String eName;
    double salary;

    // Constructor
    Employee(int n, String name, double sal) {
        eNo = n;
        eName = name;
        salary = sal;
    }
}

public class Employer {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter number of employees:");
        int n = s.nextInt();

        Employee[] e = new Employee[n];

        // Input employee details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for employee " + (i + 1));

            System.out.print("Employee number: ");
            int eno = s.nextInt();

            System.out.print("Employee name: ");
            String name = s.next();

            System.out.print("Employee salary: ");
            double sal = s.nextDouble();

            e[i] = new Employee(eno, name, sal);
        }

        // Search employee
        System.out.println("\nEnter employee number to search:");
        int searchEno = s.nextInt();

        int flag = 0;

        for (Employee emp : e) {
            if (emp.eNo == searchEno) {
                System.out.println("\nEmployee Found");
                System.out.println("Employee Number: " + emp.eNo);
                System.out.println("Employee Name: " + emp.eName);
                System.out.println("Employee Salary: " + emp.salary);
                flag = 1;
                break;
            }
        }

        if (flag == 0) {
            System.out.println("Employee with empNo " + searchEno + " not found");
        }
    }
}                                                                                                                                                  