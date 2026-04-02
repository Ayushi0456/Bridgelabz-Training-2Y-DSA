import java.util.*;

class CircularTour {
    static int tour(int[] petrol, int[] dist, int n){
        int start = 0, balance = 0, deficit = 0;

        for(int i=0;i<n;i++){
            balance += petrol[i] - dist[i];

            if(balance < 0){
                start = i + 1;
                deficit += balance;
                balance = 0;
            }
        }

        return (balance + deficit >= 0) ? start : -1;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] petrol = new int[n];
        int[] dist = new int[n];

        for(int i=0;i<n;i++) petrol[i] = sc.nextInt();
        for(int i=0;i<n;i++) dist[i] = sc.nextInt();

        System.out.println(tour(petrol, dist, n));
        sc.close();
    }
}
