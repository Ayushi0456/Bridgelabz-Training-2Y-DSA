public class FirstNegative {
    public static void main(String[] args) {
        int[] arr = {5, 3, -2, 7, -8};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                System.out.println("Index: " + i);
                return;
            }
        }
        System.out.println("-1");
    }
}
