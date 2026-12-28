package Interface;

abstract class Game {
    abstract void play();
}

class Role extends Game {
    public void play() {
        System.out.println("게임을 시작합니다.");
    }
    void finish() {
        System.out.println("게임을 종료합니다.");
    }
}


public class GameMain {
    public static void main(String[] args) {
        Game g;
        Role r;
//        g = new Game();
        r = new Role();
        r.play();
        r.finish();
        g = r;
        g.play();
//      g.finish();

    }
}
