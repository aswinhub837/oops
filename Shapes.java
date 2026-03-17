import java.util.Scanner;

public class Shapes {

    // Area of Circle
    void area(int r1) {
        System.out.println("\nArea of circle with radius " + r1 + " = " + 3.14 * r1 * r1);
    }

    // Area of Rectangle
    void area(int l1, int b1) {
        System.out.println("\nArea of rectangle with dimensions " + l1 + " x " + b1 + " = " + (l1 * b1));
    }

    // Area of Cuboid
    void area(int l2, int b2, int h2) {
        System.out.println("\nArea of cuboid with dimensions " + l2 + " x " + b2 + " x " + h2 + " = " + (l2 * b2 * h2));
    }

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter length:");
        int l = s.nextInt();

        System.out.println("Enter breadth:");
        int b = s.nextInt();

        System.out.println("Enter height:");
        int h = s.nextInt();

        System.out.println("Enter radius:");
        int r = s.nextInt();

        Shapes ob = new Shapes();

        ob.area(r);
        ob.area(l, b);
        ob.area(l, b, h);
    }
}