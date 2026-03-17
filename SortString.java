import java.util.Arrays;
import java.util.Scanner;

public class SortString {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter the number of strings:");
        int n = s.nextInt();
        s.nextLine();   // consume leftover newline

        String str[] = new String[n];

        System.out.println("Enter strings:");
        for (int i = 0; i < n; i++) {
            str[i] = s.nextLine();
        }

        Arrays.sort(str);

        System.out.println("\nSorted strings:");
        for (String word : str) {
            System.out.println(word);
        }

        s.close();
    }
}
