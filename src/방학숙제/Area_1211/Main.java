//1211 이윤재
package Area_1211;

abstract class Shape {
    private String name;
    public Shape(String name) {
        this.name = name;
    }
    public abstract double calcArea(int a, int b);
    public void printResult() {
        System.out.println("도형 : " + name);
    }
}

class Rectangle extends Shape {
    public Rectangle(String name) {
        super(name);
    }
    public double calcArea(int a, int b) {
        return a * b;
    }
    public void printResult(int a, int b) {
        printResult();
        System.out.println("밑변 : " + a);
        System.out.println("높이 : " + b);
        System.out.println("넓이 : " + calcArea(a, b));
    }
}

class Triangle extends Shape {
    public Triangle(String name) {
        super(name);
    }
    public double calcArea(int a, int b) {
        return  0.5 * a * b;
    }
    public void printResult(int a, int b) {
        printResult();
        System.out.println("밑변 : " + a);
        System.out.println("높이 : " + b);
        System.out.println("넓이 : " + calcArea(a, b));
    }
}



public class Main {
    public static void main() {
        Rectangle rect = new Rectangle("사각형");
        Triangle tri = new Triangle("삼각형");

        rect.printResult(7, 3);
        System.out.println();
        tri.printResult(7, 3);
        System.out.println();
        tri.printResult(15, 28);
        System.out.println();
        rect.printResult(12, 5);

    }
}
