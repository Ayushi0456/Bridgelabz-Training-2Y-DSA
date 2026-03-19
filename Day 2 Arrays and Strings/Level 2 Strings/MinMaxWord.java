import java.util.*;

public class MinMaxWord {

    public static int findLength(String str) {
        int i = 0;
        try {
            while (true) str.charAt(i++);
        } catch (Exception e) {
            return i;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        String[] words = text.split(" ");

        String min = words[0];
        String max = words[0];

        for (String word : words) {
            if (findLength(word) < findLength(min)) min = word;
            if (findLength(word) > findLength(max)) max = word;
        }

        System.out.println("Shortest: " + min);
        System.out.println("Longest: " + max);
        sc.close();
    }
}