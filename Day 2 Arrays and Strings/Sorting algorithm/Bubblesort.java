import java.util.*;

public class Bubblesort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] marks = new int[10];

        System.out.println("Enter 10 marks:");
        for (int i = 0; i < 10; i++) {
            marks[i] = sc.nextInt();
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9 - i; j++) {
                if (marks[j] > marks[j + 1]) {
                    int temp = marks[j];
                    marks[j] = marks[j + 1];
                    marks[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted Marks:");
        for (int m : marks) {
            System.out.print(m + " ");
            sc.close();
        }
    }
}
