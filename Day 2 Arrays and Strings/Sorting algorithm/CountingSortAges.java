import java.util.*;

public class CountingSortAges {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];

        System.out.println("Enter 10 ages (10-18):");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        int[] count = new int[19];

        for (int i = 0; i < 10; i++) {
            count[arr[i]]++;
        }

        int index = 0;

        for (int i = 10; i <= 18; i++) {
            while (count[i] > 0) {
                arr[index++] = i;
                count[i]--;
            }
        }

        System.out.println("Sorted Ages:");
        for (int x : arr) {
            System.out.print(x + " ");
            sc.close();
        }
    }
}
