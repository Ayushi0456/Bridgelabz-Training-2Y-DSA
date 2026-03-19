import java.util.*;

public class CharType {

    public static String check(char ch) {
        if (ch >= 'A' && ch <= 'Z') ch += 32;

        if (ch >= 'a' && ch <= 'z') {
            if ("aeiou".indexOf(ch) != -1) return "Vowel";
            else return "Consonant";
        }
        return "Not Letter";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        System.out.println("Char\tType");
        for (int i = 0; i < str.length(); i++) {
            System.out.println(str.charAt(i) + "\t" + check(str.charAt(i)));
            sc.close();
        }
    }
}
