import java.util.Scanner;

public class LowerCaseDemo {

    public static String convertLower(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch + 32);
            }
            result += ch;
        }
        return result;
    }

    public static boolean compare(String s1, String s2) {
        if (s1.length() != s2.length())
            return false;

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String lower1 = convertLower(text);
        String lower2 = text.toLowerCase();

        System.out.println("Using ASCII: " + lower1);
        System.out.println("Using built-in: " + lower2);
        System.out.println("Are equal? " + compare(lower1, lower2));
        sc.close();
}
}
