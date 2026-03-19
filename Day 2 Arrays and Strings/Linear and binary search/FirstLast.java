public class FirstLast {
    public static void main(String[] args) {
        int[] arr = {1,2,2,2,3,4};
        int target = 2;

        int first = -1, last = -1;

        // First occurrence
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] >= target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
            if (arr[mid] == target) first = mid;
        }

        // Last occurrence
        left = 0; right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
            if (arr[mid] == target) last = mid;
        }

        System.out.println("First: " + first + " Last: " + last);
    }
}
