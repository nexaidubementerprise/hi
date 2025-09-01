import java.util.ArrayList;
import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Character> charList = new ArrayList<>();

        System.out.println("Enter characters for the string (type '0' to stop):");
        while (true) {
            char ch = sc.next().charAt(0);
            if (ch == '0') break;  // stop input on '0'
            charList.add(ch);
        }

        // Construct string from ArrayList
        StringBuilder sb = new StringBuilder();
        for (char c : charList) {
            sb.append(c);
        }
        String original = sb.toString();

        // Display the constructed string
        System.out.println("\nConstructed String: " + original);

        // Find its length
        System.out.println("Length of String: " + original.length());

        // Find its reverse
        String reversed = new StringBuilder(original).reverse().toString();
        System.out.println("Reversed String: " + reversed);

        // Make two words of equal length (if possible)
        if (original.length() % 2 == 0) {
            String part1 = original.substring(0, original.length() / 2);
            String part2 = original.substring(original.length() / 2);
            System.out.println("First Half: " + part1);
            System.out.println("Second Half: " + part2);
        } else {
            System.out.println("The string length is odd, cannot split into two equal halves.");
        }

        sc.close();
    }
}
