package pack02.UpDownCasting;

class Parent2 {
    String name;
    void pr() {
        System.out.println("부모 클래스의 pr메소드");
    }
}

class Child2 extends Parent2 {
    String desc;
    public void pr() {
        System.out.println("자식 클래스의 pr메소드");
    }
}

public class UpcastingDownCasting {
    public static void main(String[] args) {
        Parent2 p = new Child2();
        p.name = "Developer";
        Child2 c = (Child2)p;
        c.desc = "나는 프로그래머";
        System.out.println(c.desc);
        c.pr();
        System.out.println(c.name);
        Child2 c2 = new Child2();
        c2.name = "프로그래머";
        Parent2 p2 = c2;
        p2.pr();
        System.out.println(p2.name);
//        System.out.println(p2.desc); 오류

    }
}
