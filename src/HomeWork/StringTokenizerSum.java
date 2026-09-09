package HomeWork;

import java.util.StringTokenizer;
public class StringTokenizerSum {
    public static void main(String[] args) {
        String str = "78&93";
        StringTokenizer st = new StringTokenizer(str, "&");
        String ints = "";
        String ints2 = "";
        while(st.hasMoreTokens()) {
            ints = st.nextToken();
            ints2 = st.nextToken();
        }
        Integer f = Integer.parseInt(ints);
        Integer f2 = Integer.parseInt(ints2);

        System.out.println("합: " + (f + f2));
        System.out.println("평균: " + (f + f2) / 2);
    }
}
