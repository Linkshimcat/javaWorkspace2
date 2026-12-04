package HomeWork;

interface Plane {
    public void fly();
    public int carry();
}

class AirMoon implements Plane{
    public void fly() {
        System.out.println("AirMoon Fly01310편이 비행 중입니다");
    }
    public int carry() {
        return 350;
    }
}

class AirJeju implements Plane{
    public void fly() {
        System.out.println("AirJeju Fly01315편이 비행 중입니다");
    }
    public int carry() {
        return 200;
    }
}

public class AirPlane {
    public static void main(String[] args) {
        AirMoon airMoon = new AirMoon();
        airMoon.fly();
        System.out.println("탑승객 수는 " + airMoon.carry() + "입니다");
        System.out.println("-------------------------------");
        AirJeju airJeju = new AirJeju();
        airJeju.fly();
        System.out.println("탑승객 수는 " + airJeju.carry() + "입니다");
    }
}
