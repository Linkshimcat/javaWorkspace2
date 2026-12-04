package 자바시험;

class Animal {

}

class Dog extends Animal {
    public void play() {
        System.out.println("멍멍");
    }
}

class Cat extends Animal {

}

public class TypeOF {
    public static void main(String[] args) {
        Animal d = new Dog();
        Animal c = new Cat();
        Animal a = new Animal();

        Dog dd = new Dog();
        dd.play();
        
    }
}
