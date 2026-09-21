package HomeWork;

abstract class Shape {
    public void draw() {
        System.out.println("그리다");
    }
    abstract void cal_area();
 }

 class Reactangle extends Shape {
    public void draw() {
        System.out.println("사각형을 그립니다");
    }
    void cal_area() {
        System.out.println("사각형의 면적은 15입니다");
    }
 }

class Triangle extends Shape {
    public void draw() {
        System.out.println("삼각형을 그립니다");
    }
    void cal_area() {
        System.out.println("사각형의 면적은 15입니다");
    }
}

class Circle extends Shape {
    public void draw() {
        System.out.println("원을 그립니다");
    }
    void cal_area() {
        System.out.println("원의 면적은 78.5입니다");
    }
}

public class Abstract_Test4 {
    public static void main(String[] args) {
        Shape reactangle = new Reactangle();
        reactangle.cal_area();
        reactangle.draw();
        System.out.println("------------------");
        Shape circle = new Circle();
        circle.cal_area();
        circle.draw();
    }
}
