import java.util.*;

public class Day86_FirstRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        HashSet<Character> set = new HashSet<>();

        for (char ch : str.toCharArray()) {
            if (ch == ' ') {
                continue;
            }

            if (!set.add(ch)) {
                System.out.println("First repeating character: " + ch);
                sc.close();
                return;
            }
        }

        System.out.println("No repeating character found.");

        sc.close();
    }
}