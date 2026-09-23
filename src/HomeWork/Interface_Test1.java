package HomeWork;

interface Shapes {
    public static final String name = "도형";
    abstract void draw();
    abstract double getArea();
}

class Circles implements Shapes {
    int r;
    public Circles(int r) {
        this.r = r;
    }
    public void draw() {
        System.out.println("원을 그리다.");
    }
    public double getArea() {
        return Math.PI*r*r;
    }
}

public class Interface_Test1 {
    public static void main(String[] args) {
        Circles circles = new Circles(5);
        circles.draw();
        System.out.println("원의 넓이는: " + circles.getArea());
    }
}
