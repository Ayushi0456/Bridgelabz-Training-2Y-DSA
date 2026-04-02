import java.util.*;

class PairWithSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++) arr[i] = sc.nextInt();

        int target = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();

        for(int num : arr){
            if(set.contains(target - num)){
                System.out.println("Pair Found");
                return;
            }
            set.add(num);
        }
        System.out.println("No Pair Found");        
    }
}
