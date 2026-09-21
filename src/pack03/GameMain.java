package pack03;

interface GameCharacter {
    int hp = 100;
    int mp = 200;
    void attack();
    void move();
}

class Warrior implements GameCharacter {
    public void attack() {
        System.out.println("칼로 공격합니다.");
    }
    public void move() {
        System.out.println("칼로 공격합니다.");
    }
}

class Wizard implements GameCharacter {
    public void attack() {
        System.out.println("마법으로 공격합니다.");
    }
    public void move() {
        System.out.println("칼로 공격합니다.");
    }
}

public class GameMain {
    public static void main(String[] args) {
        GameCharacter gc1 = new Warrior();
        GameCharacter gc2 = new Wizard();
        gc1.attack();
        gc2.attack();
    }
}
