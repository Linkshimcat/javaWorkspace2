package HomeWork;

import java.util.Scanner;
public class ScannerCal {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print("정수를 입력하세요: ");
         int a = sc.nextInt();
         System.out.print("정수를 입력하세요: ");
         int b = sc.nextInt();
         System.out.print("수식 문자 입력하세요: ");
         String any = sc.next();

         switch(any) {
             case "+" : System.out.println(a + " + " + b + " = " + (a+b)); break;
             case "-" : System.out.println(a + " - " + b + " = " + (a-b)); break;
             case "*" : System.out.println(a + " * " + b + " = " + (a*b)); break;
             case "/" : System.out.println(a + " / " + b + " = " + (a/b)); break;
         }
    }
}
