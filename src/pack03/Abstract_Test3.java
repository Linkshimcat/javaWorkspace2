package pack03;

abstract class Car {
    String car_Name;
    public abstract void speedUp();
    public abstract void speedDown();
    public abstract int door_Cnt();
}

class Benz extends Car {
    String car_NameC = "Benz";
    public  Benz(String car_Name) {
        this.car_Name = car_Name;
    }
    public void speedUp() {
        System.out.println(car_Name + "의 속도를 올린다");
    }
    public void speedDown() {
        System.out.println(car_Name + "의 속도를 내린다");
    }
    public  int door_Cnt() {
        return 4;
    }
}

class Ferrari extends Car {
    String car_NameC = "Ferrari";
    public  Ferrari(String car_Name) {
        this.car_Name = car_Name;
    }
    public void speedUp() {
        System.out.println(car_Name + "의 속도를 올린다");
    }
    public void speedDown() {
        System.out.println(car_Name + "의 속도를 내린다");
    }
    public  int door_Cnt() {
        return 2;
    }
}

public class Abstract_Test3 {
    public static void main(String[] args) {
        Benz benz = new Benz("벤츠");
        System.out.println("차 이름:" + benz.car_NameC);
        benz.speedUp();
        benz.speedDown();
        Ferrari ferrari = new Ferrari("페라리");
        System.out.println("차 이름:" + ferrari.car_NameC);
        ferrari.speedUp();
        ferrari.speedDown();
    }
}
