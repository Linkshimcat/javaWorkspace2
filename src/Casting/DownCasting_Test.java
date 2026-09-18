package Casting;

class Parent {
    public void methood1() {
        System.out.println("Parent의 methood1");
    }
}

class Child extends Parent {
    public void methood1() {
        System.out.println("Child의 오버라이딩된 methood1");
    }
    public void methood2() {
        System.out.println("Child의 methood2");
    }
}

public class DownCasting_Test {
    public static void main(String[] args) {
        Parent child1 = new Parent();
        Child child2 = (Child)child1;
        child1.methood1();
//        child1.methood2();
        child2.methood1();
        child2.methood2();
    }

}
