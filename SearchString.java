import java.util.Scanner;

public class SearchString {
    public static void main(String[] args) {

        int i, pos = 0;
        boolean state = false;

        Scanner s = new Scanner(System.in);

        System.out.println("Enter number of elements in array:");
        int num = s.nextInt();
        s.nextLine();   // clear buffer

        String word[] = new String[num];

        System.out.println("Enter " + num + " words:");
        for (i = 0; i < num; i++) {
            word[i] = s.nextLine();
        }

        System.out.println("Enter element to be searched:");
        String search = s.nextLine();

        for (i = 0; i < num; i++) {
            if (word[i].equals(search)) {
                pos = i + 1;
                state = true;
                break;
            }
        }

        if (state) {
            System.out.println("Element found at position " + pos);
        } else {
            System.out.println("Element not found");
        }

        s.close();
    }
}
