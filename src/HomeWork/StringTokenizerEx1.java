package HomeWork;

import java.util.Scanner;
import java.util.StringTokenizer;
public class StringTokenizerEx1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("문자열 입력: ");
        String str = sc.nextLine();
        for (int i = 1; i <= str.length(); i++) {
            String result = str.substring(i) + str.substring(0, i);
            System.out.println(result);
        }

    }
}
