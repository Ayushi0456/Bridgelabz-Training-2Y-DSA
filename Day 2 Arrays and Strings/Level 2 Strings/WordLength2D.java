import java.util.*;

public class WordLength2D {

    public static int findLength(String str) {
        int i = 0;
        try {
            while (true) str.charAt(i++);
        } catch (Exception e) {
            return i;
        }
    }

    public static String[] split(String str) {
        return str.split(" ");
    }

    public static String[][] getWordLength(String[] words) {
        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        String[] words = split(text);
        String[][] result = getWordLength(words);

        System.out.println("Word\tLength");
        for (String[] row : result) {
            System.out.println(row[0] + "\t" + Integer.parseInt(row[1]));
            sc.close();
        }
    }
}