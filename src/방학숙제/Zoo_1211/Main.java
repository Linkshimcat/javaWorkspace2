// 1211 이윤재
package Zoo_1211;

class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public void sound() {
        System.out.println();
    }

    public String getName() {
        return name;
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    public void sound() {
        System.out.println("멍멍!");
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
    public void sound() {
        System.out.println("야옹!");
    }
}

public class Main {
    public static void main() {
        Animal[] animals = {
                new Dog("바둑이"),
                new Cat("나비"),
                new Dog("누렁이"),
                new Dog("흰둥이"),
                new Cat("노랑이")
        };

        System.out.println("<<동물 소리>>");
        for (Animal animal : animals) {
            System.out.print(animal.getName() + " : ");
            animal.sound();
        }
    }
}
