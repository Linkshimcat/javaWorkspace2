package pack01;

import java.util.StringTokenizer;
public class StringTokenizerEx1 {
    public static void main(String[] args) {
        StringTokenizer stringTokenizer = new StringTokenizer("Happy Meister \nIT AI");
        while(stringTokenizer.hasMoreTokens()) {
            System.out.print(stringTokenizer.nextToken()+"  ");
        }
    }
}
