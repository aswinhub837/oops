import java.util.Scanner;

public class SearchNum {
    public static void main(String args[]) {

        int i, pos = 0;
        boolean found = false;

        Scanner s = new Scanner(System.in);

        System.out.println("Enter number of elements:");
        int n = s.nextInt();

        int ar[] = new int[n];

        System.out.println("Enter elements:");
        for (i = 0; i < n; i++) {
            ar[i] = s.nextInt();
        }

        System.out.println("Enter element to be searched:");
        int e = s.nextInt();

        for (i = 0; i < n; i++) {
            if (ar[i] == e) {
                found = true;
                pos = i + 1;
                break;
            }
        }

        if (found) {
            System.out.println(e + " found at position " + pos);
        } else {
            System.out.println(e + " is not found");
        }

        s.close();
    }
}
