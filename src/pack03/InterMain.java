package pack03;

interface Animal {
    void move();
//    default void eat() {
//
//    }
}

class Dog implements Animal {
    public void move() {
        System.out.println("걸어간다");
    }
}

public class InterMain {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.move();
    }
}
