package pack01;

import java.util.StringTokenizer;
public class StringTokenizerEx3 {
    public static void main(String[] args) {
        StringTokenizer stringTokenizer = new StringTokenizer("Happy#Meister#IT#Arificial#Intelligence!!", "#", false);
        while(stringTokenizer.hasMoreTokens()) {
            System.out.print(stringTokenizer.nextToken()+"  ");
        }
    }
}
