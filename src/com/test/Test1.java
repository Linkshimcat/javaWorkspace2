package com.test;
import java.util.Scanner;
public class Test1 {
    public static void main(String[] args) {
//        키보드로부터 주민 번호를 입력하세요.
        Scanner sc = new Scanner(System.in);
        System.out.print("주민번호를 입력하세요:");
        String jumin = sc.next();
    /*    if (jumin.charAt(7) == '3' ||jumin.charAt(7) == '1' ) {
            System.out.println("남자입니다.");
        }
        if (jumin.charAt(7) == '2' || jumin.charAt(7) == '4' ) {
            System.out.println("여자입니다.");
        }*/

        // switch 문
        char ch = jumin.charAt(7);
        switch (ch) {
            case '3': case '1' :
                System.out.println("남자입니다.");
                break;
            case '2' : case '4' :
                System.out.println("여자입니다.");
                break;
            default:
                System.out.println("성별확인후 재입력하세요.");
        }
    }
}
