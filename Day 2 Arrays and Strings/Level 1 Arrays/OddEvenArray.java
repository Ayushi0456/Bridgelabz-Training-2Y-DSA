import java.util.Scanner;

public class OddEvenArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if (num <= 0) {
            System.out.println("Invalid input");
        }

        int[] even = new int[num / 2 + 1];
        int[] odd = new int[num / 2 + 1];

        int eIndex = 0, oIndex = 0;

        for (int i = 1; i <= num; i++) {
            if (i % 2 == 0)
                even[eIndex++] = i;
            else
                odd[oIndex++] = i;
        }

        System.out.println("Even numbers:");
        for (int i = 0; i < eIndex; i++)
            System.out.print(even[i] + " ");

        System.out.println("\nOdd numbers:");
        for (int i = 0; i < oIndex; i++)
            System.out.print(odd[i] + " ");
        sc.close();
    }
}