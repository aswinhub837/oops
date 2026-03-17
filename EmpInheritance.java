import java.util.Scanner;

class Employ2 {
    int empid;
    String name, address;
    double salary;

    Employ2(int no, String na, double sal, String addr) {
        empid = no;
        name = na;
        salary = sal;
        address = addr;
    }
}

class Teacher extends Employ2 {
    String dept, subject;

    Teacher(int no, String na, double sal, String addr, String dept, String sub) {
        super(no, na, sal, addr);  // call parent constructor
        this.dept = dept;
        this.subject = sub;
    }

    void display() {
        System.out.println("Employee id: " + empid);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Address: " + address);
        System.out.println("Department: " + dept);
        System.out.println("Subject: " + subject);
        System.out.println();
    }
}

public class EmpInheritance {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter no of employees:");
        int num = s.nextInt();

        Teacher arr[] = new Teacher[num];

        for (int i = 0; i < num; i++) {
            System.out.println("\nEnter employee " + (i + 1) + " details:");
            System.out.println("id name salary address dept subject");

            int empid = s.nextInt();
            String name = s.next();
            double salary = s.nextDouble();
            String address = s.next();
            String dept = s.next();
            String subject = s.next();

            arr[i] = new Teacher(empid, name, salary, address, dept, subject);
        }

        System.out.println("\nEmployee details:");
        for (int i = 0; i < num; i++) {
            arr[i].display();
        }

        s.close();
    }
}