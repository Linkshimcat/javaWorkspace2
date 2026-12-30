//1211 이윤재
package 방학숙제.Move_1211;

interface Moveable {
    void start();
    void stop();

}

class Car implements Moveable {
    private int speed;
    public Car(int speed) {
        this.speed = speed;
    }
    public void start() {
        System.out.println("자동차가 출발합니다. (속도 : " + speed + "km/h)");
    }
    public void stop() {
        System.out.println("자동차가 멈춥니다.");
    }
}

class Bike implements Moveable {
    private int gear;
    public Bike(int gear) {
        this.gear = gear;
    }
    public void start() {
        System.out.println("자전거가 출발합니다. (기어 : " + gear + "단)");
    }
    public void stop() {
        System.out.println("자전거가 멈춥니다.");
    }
}

public class Main {
    public static void main() {
        Car car = new Car(60);
        Bike bike = new Bike(3);

        car.start();
        bike.start();
        car.stop();
        bike.stop();
    }
}
