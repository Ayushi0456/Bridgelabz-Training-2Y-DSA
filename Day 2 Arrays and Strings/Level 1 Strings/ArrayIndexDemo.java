import java.util.Scanner;

public class ArrayIndexDemo {

    public static void generate(String[] arr) {
        System.out.println(arr[arr.length]); // invalid
    }

    public static void handle(String[] arr) {
        try {
            System.out.println(arr[arr.length]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Handled ArrayIndexOutOfBoundsException");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] arr = new String[3];
        for (int i = 0; i < 3; i++) {
            arr[i] = sc.next();
        }

        handle(arr);
        sc.close();
    }
}

