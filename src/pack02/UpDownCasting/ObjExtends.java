package pack02.UpDownCasting;

class Parent {
    public void pr() {
        System.out.println("부모 클래스의 pr 메소드");
    }
}

class Child extends Parent {
    public void pr() {
        System.out.println("자식 클래스의 pr 메소드");
    }
}


public class ObjExtends {
    public static void main(String[] args) {
        Parent obj1 = (Parent) new Child();
        Parent obj2 = (Parent) new Child();
        Parent obj3 = new Parent();
        obj1.pr();
        obj2.pr();
        obj3.pr();
    }
}
