import java.util.Scanner;

public class UniqueChars {
    public static int getLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {}
        return count;
    }

    public static char[] uniqueChars(String str) {
        int n = getLength(str);
        char[] temp = new char[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (ch == str.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                temp[index++] = ch;
            }
        }

        char[] result = new char[index];
        for (int i = 0; i < index; i++) result[i] = temp[i];

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        char[] result = uniqueChars(str);

        for (char c : result) {
            System.out.print(c + " ");
            sc.close();
        }
    }
}
