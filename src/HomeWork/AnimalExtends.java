package HomeWork;

class Animal {
    public void cry() {
        System.out.println("동물이 울어요.");
    }
}

class Dog extends Animal {
    public void cry() {
        System.out.println("강아지가 울어요.");
    }
}

class Cat extends Animal {
    public void cry() {
        System.out.println("고양이가 울어요.");
    }
}

public class AnimalExtends {
    public static void main(String[] args) {
        Animal dogs = new Dog();
        Dog dogs1 = (Dog) dogs;
        dogs1.cry();
        Animal cat = new Cat();
        Cat Cat1 = (Cat) cat;
        Cat1.cry();
    }
}
