import java.util.Scanner;

public class Grades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        double[] percent = new double[n];
        String[] grade = new String[n];

        for (int i = 0; i < n; i++) {
            double p = sc.nextDouble();
            double c = sc.nextDouble();
            double m = sc.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Invalid! Re-enter");
                i--;
                continue;
            }

            percent[i] = (p + c + m) / 3;

            if (percent[i] >= 90) grade[i] = "A";
            else if (percent[i] >= 75) grade[i] = "B";
            else grade[i] = "C";
        }

        for (int i = 0; i < n; i++)
            System.out.println(percent[i] + " " + grade[i]);
        sc.close();
    }
}