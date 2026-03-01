import java.util.Scanner;

public class IllegalArgumentDemo {

    public static void generate(String text) {
        System.out.println(text.substring(5, 2));
    }

    public static void handle(String text) {
        try {
            System.out.println(text.substring(5, 2));
        } catch (IllegalArgumentException e) {
            System.out.println("Handled IllegalArgumentException");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.next();
        handle(text);
        sc.close();
    }
}
