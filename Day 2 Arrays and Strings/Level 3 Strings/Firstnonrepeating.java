import java.util.Scanner;

public class Firstnonrepeating {

    public static char findChar(String str) {
        int[] freq = new int[256];

        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }
        for (int i = 0; i < str.length(); i++) {
            if (freq[str.charAt(i)] == 1)
                return str.charAt(i);
        }
        return '0';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        char result = findChar(str);
        System.out.println("First non-repeating: " + result);
        sc.close();
    }
}

