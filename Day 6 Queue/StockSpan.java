import java.util.*;

class StockSpan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] price = new int[n];
        for(int i=0;i<n;i++) price[i] = sc.nextInt();

        Stack<Integer> st = new Stack<>();
        int[] span = new int[n];

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && price[st.peek()] <= price[i]){
                st.pop();
            }

            span[i] = st.isEmpty() ? i+1 : i - st.peek();
            st.push(i);
        }

        System.out.println(Arrays.toString(span));
        sc.close();
    }
}
