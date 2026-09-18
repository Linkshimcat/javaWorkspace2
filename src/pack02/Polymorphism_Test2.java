package pack02;

class Parent {
    int num = 100;
    String str = "parent";

    public void methood1() {
        System.out.println("Parent의 methood1");
    }
    public void methood2() {
        System.out.println("Parent의 methood2");
    }
}

class Child extends Parent {
    int num = 300;
    String str = "child";
    /*
    public void methood1() {
        System.out.println("Child의 methood1");
    }
    public void methood2() {
        System.out.println("Child의 methood2");
    }
    */

}

public class Polymorphism_Test2 {
    public static void main(String[] args) {
        System.out.println("부모 타입의 참조 변수로 자식 객체를 참조");
        Parent child1 = new Child();
        System.out.println("num:" + child1.num);
        System.out.println("str:" + child1.str);
        child1.methood1();
        child1.methood2();
        System.out.println("-------------------");
        System.out.println("자기 자신의 참조 변수로 자식 객체를 참조");
        Child child2 = new Child();
        System.out.println("num:" + child2.num);
        System.out.println("str:" + child2.str);
        child2.methood1();
        child2.methood2();

    }
}
