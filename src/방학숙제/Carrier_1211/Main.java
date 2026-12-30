//1211 이윤재
package Carrier_1211;

class Vehicle {
    private String model;
    public Vehicle(String model) {
        this.model = model;
    }

    public void showInfo() {
        System.out.print(model + " : ");
    }

    public String getModel() {
        return model;
    }
}

class Car extends Vehicle {
    public Car(String model) {
        super(model);
    }

    public void showInfo() {
        super.showInfo();
        System.out.println("휘발유");
    }
}

class Bus extends Vehicle {
    public Bus(String model) {
        super(model);
    }

    public void showInfo() {
        super.showInfo();
        System.out.println("경유");
    }
}

public class Main {
    public static void main() {
        Vehicle[] vehicles = {
                new Car("그랜저"),
                new Bus("유니버스"),
                new Bus("그랜버드"),
                new Car("팰리세이드"),
                new Bus("에어로시티"),

        };
        System.out.println("<<자동차 모델 및 연료>>");
        for (Vehicle vehicle : vehicles) {
            vehicle.showInfo();
        }
    }
}
