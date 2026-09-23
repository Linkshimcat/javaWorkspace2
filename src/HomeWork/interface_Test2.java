package HomeWork;

interface Person {
    public void walk();
    public void live();
}

interface Father extends Person{}
interface Mother extends Person{}

class Child implements Father,Mother {
    public void walk() {
        System.out.println("산책을 간다.");
    }
    public void live() {
        System.out.println("서울에 산다.");
    }
    public void study() {
        System.out.println("학교에 가서 공부한다.");
    }
}


public class interface_Test2 {
    public static void main(String[] args) {
        Child child = new Child();
        child.walk();
        child.live();
        child.study();
    }
}
