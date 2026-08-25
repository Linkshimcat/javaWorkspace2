package com.section;
import java.util.Scanner;

public class First {
    int a;
    public void setA(int a) {
        this.a = a;
    }
    public int getA(int a) {
        return this.a = a;
    }
    public static void add(int a, int b) {
        System.out.println(a + b);
    }

    public static class Friend{
        String name; //멤버 변수

        public Friend() {
            this.name = "이윤재";
        }
        public void setName(String name) { //setter는 파라미터가 필요함.
            this.name = name;
            System.out.println(name);
        }
        public String getName() { //getter는 파라미터가 필요없음.
            return this.name = name;
        }
    }

    public static void main(String[] args) { // 시작을 알려줌
        Scanner sc = new Scanner(System.in);

        Friend f1 = new Friend();
        Friend f2 = new Friend();
        String result = f1.getName();
        System.out.println(result);
        f2.setName("티니핑");

        System.out.print("a>>");
        int a = sc.nextInt();
        add(a, 4);
    }

}
