package pack02;

class Car {
    private String carName;
    String color;
    String brand;

    public void drive(String carName, String color, String brand) {
        System.out.println(brand + " " + carName + " 차가 운전하다" + " 색상은 " + color);
    }
    public void stop() {
        System.out.println("차 운행을 멈춥니다.");
    }
}

class Taxi extends Car {
    public void drive(String carName, String color, String brand) {
        System.out.println(brand + " " + carName + " 차가 운전하다" + " 색상은 " + color);
    }
    public void stop() {
        System.out.println("차 운행을 멈춥니다.");
    }
}

class sedan extends Car {
    public void drive(String carName, String color, String brand) {
        System.out.println(brand + " " + carName + " 차가 운전하다" + " 색상은 " + color);
    }
    public void stop() {
        System.out.println("차 운행을 멈춥니다.");
    }
}

class Bus extends Car {
    public void drive(String carName, String color, String brand) {
        System.out.println(brand + " " + carName + " 차가 운전하다" + " 색상은 " + color);
    }
    public void stop() {
        System.out.println("차 운행을 멈춥니다.");
    }
}

class Truck extends Car {
    public void drive(String carName, String color, String brand) {
        System.out.println(brand + " " + carName + " 차가 운전하다" + " 색상은 " + color);
    }
    public void stop() {
        System.out.println("차 운행을 멈춥니다.");
    }
}


public class CarOverriding {
    public static void main(String[] args) {
        Taxi taxi = new Taxi();
        taxi.drive("제네시스", "흰색", "현대");
        taxi.stop();
        sedan sedan = new sedan();
        sedan.drive("K5", "검은색", "기아");
        sedan.stop();
        Bus bus = new Bus();
        bus.drive("01번", "초록색", "마을버스");
        bus.stop();
        Truck truck = new Truck();
        truck.drive("중형FE", "파란색", "볼보트럭");
        truck.stop();
    }
}
