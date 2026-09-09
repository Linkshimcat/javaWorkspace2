package HomeWork;

import java.util.StringTokenizer;
public class StringTokenizerEx {
    public static void main(String[] args) {
        StringTokenizer stk = new StringTokenizer("해피마이스터고&대한고&민국고&워싱턴고", "&");
        while(stk.hasMoreTokens()) {
            System.out.println(stk.nextToken() + " ");
        }
    }
}
