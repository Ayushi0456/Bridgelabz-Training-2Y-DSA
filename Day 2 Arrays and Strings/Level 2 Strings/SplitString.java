import java.util.*;

public class SplitString {

    public static int findLength(String str) {
        int i = 0;
        try {
            while (true) str.charAt(i++);
        } catch (Exception e) {
            return i;
        }
    }

    public static String[] customSplit(String str) {
        int len = findLength(str);
        int spaces = 0;

        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') spaces++;
        }

        String[] words = new String[spaces + 1];
        int start = 0, index = 0;

        for (int i = 0; i <= len; i++) {
            if (i == len || str.charAt(i) == ' ') {
                words[index++] = str.substring(start, i);
                start = i + 1;
            }
        }
        return words;
    }

    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String[] custom = customSplit(text);
        String[] builtIn = text.split(" ");

        System.out.println("Are both same? " + compareArrays(custom, builtIn));
        sc.close();
    }
}
