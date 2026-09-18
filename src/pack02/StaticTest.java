package pack02;

class SParent {
    static void display() {
        System.out.println("SParent의 display()");
    }
}

class SChild extends SParent {
    static void display() {
        System.out.println("SChild의 display()");
    }
}


public class StaticTest {
    public static void main(String[] args) {
//      메서드 OverrHiding
        SParent sp = new SParent();
        sp.display();
        SChild sc = new SChild();
        sc.display();

        SParent spc = new SChild();
        spc.display();
    }
}
