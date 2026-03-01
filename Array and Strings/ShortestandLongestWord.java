import java.util.Scanner;

public class ShortestandLongestWord {

    public static int findLength(String text) {
        int count = 0;
        for (char ch : text.toCharArray()) {
            count++;
        }
        return count;
    }

    public static String[] splitWords(String text) {
        int len = findLength(text);
        String[] temp = new String[len];
        int index = 0;
        String word = "";

        for (int i = 0; i < len; i++) {
            char ch = text.charAt(i);

            if (ch != ' ') {
                word += ch;
            } else {
                if (!word.equals("")) {
                    temp[index++] = word;
                    word = "";
                }
            }
        }

        if (!word.equals("")) {
            temp[index++] = word;
        }

        String[] words = new String[index];
        for (int i = 0; i < index; i++) {
            words[i] = temp[i];
        }

        return words;
    }

    public static String[][] create2DArray(String[] words) {
        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }

        return result;
    }

    public static int[] findShortestLongest(String[][] data) {
        int minIndex = 0, maxIndex = 0;

        for (int i = 1; i < data.length; i++) {
            int length = Integer.parseInt(data[i][1]);
            int minLength = Integer.parseInt(data[minIndex][1]);
            int maxLength = Integer.parseInt(data[maxIndex][1]);

            if (length < minLength)
                minIndex = i;

            if (length > maxLength)
                maxIndex = i;
        }

        return new int[]{minIndex, maxIndex};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String[] words = splitWords(text);
        String[][] data = create2DArray(words);

        int[] result = findShortestLongest(data);

        System.out.println("\nShortest Word: " + data[result[0]][0] +
                " (Length: " + data[result[0]][1] + ")");

        System.out.println("Longest Word: " + data[result[1]][0] +
                " (Length: " + data[result[1]][1] + ")");
                sc.close();
    }
}
