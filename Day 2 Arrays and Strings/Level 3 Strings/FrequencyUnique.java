public class FrequencyUnique {

    public static char[] unique(String str) {
        char[] temp = new char[str.length()];
        int k = 0;

        for (int i = 0; i < str.length(); i++) {
            boolean flag = true;
            for (int j = 0; j < i; j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    flag = false;
                    break;
                }
            }
            if (flag) temp[k++] = str.charAt(i);
        }

        char[] res = new char[k];
        for (int i = 0; i < k; i++) res[i] = temp[i];

        return res;
    }

    public static void main(String[] args) {
        String str = "programming";

        char[] u = unique(str);

        for (char c : u) {
            int count = 0;
            for (int i = 0; i < str.length(); i++) {
                if (c == str.charAt(i)) count++;
            }
            System.out.println(c + " -> " + count);
        }
    }
}
