import java.util.*;

public class ReverseStringsb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();

        StringBuilder sb = new StringBuilder(input);
        sb.reverse();

        System.out.println("Reversed String: " + sb.toString());
        sc.close();
    }
}