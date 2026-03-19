import java.util.Scanner;

public class IllegalArgumentDemo {

    public static void generate(String str) {
        System.out.println(str.substring(5, 2)); // start > end
    }

    public static void handle(String str) {
        try {
            System.out.println(str.substring(5, 2));
        } catch (IllegalArgumentException e) {
            System.out.println("Handled IllegalArgumentException");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        handle(str);
        sc.close();
    }
}
