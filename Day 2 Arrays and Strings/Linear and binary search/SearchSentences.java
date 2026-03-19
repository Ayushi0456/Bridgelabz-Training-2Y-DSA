public class SearchSentences {
    public static void main(String[] args) {
        String[] sentences = {
            "I love coding",
            "Java is powerful",
            "Hello world"
        };

        String target = "Java";

        for (String s : sentences) {
            if (s.contains(target)) {
                System.out.println(s);
                return;
            }
        }

        System.out.println("Not Found");
    }
}
