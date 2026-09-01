package pack01;

import java.util.StringTokenizer;
public class StringTokenizerEx2 {
    public static void main(String[] args) {
        StringTokenizer stringTokenizer = new StringTokenizer("Happy&Meister&IT&AI", "&");
        while(stringTokenizer.hasMoreTokens()) {
            System.out.print(stringTokenizer.nextToken()+"  ");
        }
    }
}
