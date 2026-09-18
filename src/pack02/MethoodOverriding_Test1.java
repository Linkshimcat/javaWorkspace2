package pack02;

class Draw {
    public void draw() {
        System.out.println("도형을 그리다.");
    }
}

class Triangle extends Draw {
    /*public void draw() {
        System.out.println("삼각형을 그리다");
    }*/
}

class Rectangle extends Draw {
    public void draw() {
        System.out.println("사각형을 그리다");
    }
}



public class MethoodOverriding_Test1 {
    public static void main(String[] args) {
        Triangle t = new Triangle();
        Rectangle r = new Rectangle();

        t.draw();
        r.draw();
    }

}
