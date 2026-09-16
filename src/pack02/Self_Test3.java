package pack02;

class Sports {
    String name;
    int player;
    public String getName() {
        return "스포츠 종류";
    }
    public int getPlayers() {
        return 0;
    }
    public void rules() {
        System.out.println("경기 규칙을 알아본다");
    }
}

class Baseball extends Sports {
    public String getName() {
        return "야구";
    }
    public int getPlayers() {
        return 9;
    }
    public void rules() {
        System.out.println("한 경기는 1이닝부터 9이닝까지이며 총 9이닝이다");
    }
}

class Vollyball extends Sports {
    public String getName() {
        return "배구";
    }
    public int getPlayers() {
        return 6;
    }
    public void rules() {
        System.out.println("총 5세트 경기로 1~4세트는 25점제 랠리 포인트 방식으로 진행된다");
    }
}



public class Self_Test3 {
    public static void main(String[] args) {
        Baseball baseball = new Baseball();
        Vollyball vollyball = new Vollyball();
        System.out.println("경기 이름: " + vollyball.getName());
        System.out.println("선수 인원: " + vollyball.getPlayers());
        System.out.print("경기 규칙: ");
        vollyball.rules();
        System.out.println("경기 이름: " + baseball.getName());
        System.out.println("선수 인원: " + baseball.getPlayers());
        System.out.print("경기 규칙: ");
        baseball.rules();
    }
}
