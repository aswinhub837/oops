import java.util.Scanner;

public class Faculty
{
    String name;
    int age;

    void getdata()
    {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the name of the faculty:");
        name = scan.nextLine();

        System.out.println("Enter the age:");
        age = scan.nextInt();
    }

    void display()
    {
        System.out.println("The name of the faculty is: " + name);
        System.out.println("The age is: " + age);
    }

    public static void main(String args[])
    {
        Faculty obj = new Faculty();

        obj.getdata();

        System.out.println("The faculty details are:");
        System.out.println("-------------------------");

        obj.display();
    }
}
