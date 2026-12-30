//1211 이윤재
package Sports_1211;

class Sport {
    private String name;
    public Sport(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void play() {}
}

class Soccer extends Sport {
    public Soccer(String name) {
        super(name);
    }

    public void play() {
        System.out.println("슛!");
    }
}

class Baseball extends Sport {
    public Baseball(String name) {
        super(name);
    }

    public void play() {
        System.out.println("홈런!");
    }

}

public class Main {
    public static void main() {
        System.out.println("<<경기 시작>>");
        Sport[] sports = {
                new Soccer("한빛FC"),
                new Baseball("푸름곰"),
                new Soccer("미림FC"),
                new Soccer("새별FC"),
                new Baseball("푸른솔"),
        };
        for (Sport sport : sports) {
            System.out.print(sport.getName() + " : ");
            sport.play();
        }
    }
}
