public class Palindrome {
    static boolean check(String str) {
        int start = 0, end = str.length() - 1;

        while (start < end) {
            if (str.charAt(start) != str.charAt(end))
                return false;
            start++;
            end--;
        }
        return true;
    }
    static boolean rec(String str, int s, int e) {
        if (s >= e) return true;
        if (str.charAt(s) != str.charAt(e)) return false;
        return rec(str, s + 1, e - 1);
    }

    public static void main(String[] args) {
        String str = "madam";

        System.out.println(check(str));
        System.out.println(rec(str, 0, str.length() - 1));
        }
}