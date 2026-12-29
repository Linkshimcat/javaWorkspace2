//1211 이윤재
package Calc_1211;

abstract class Operation {
    private String name;
    private String symbol;

    public Operation(String name, String symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public abstract int calculate(int a, int b);

    public void printResult(int a, int b) {
        System.out.println("연산: " + name);
        System.out.println("결과: " + a +  " " + symbol +  " " + b + " = " + calculate(a, b));
    }
}

class Add extends Operation {
    public Add(String name, String symbol) {
        super(name, symbol);
    }

    public int calculate(int a, int b) {
        return a + b;
    }
    public void printResult(int a, int b) {
       super.printResult(a, b);
    }
}



class Multiply extends Operation {
    public Multiply(String name, String symbol) {
        super(name, symbol);
    }

    public int calculate(int a, int b) {
        return a * b;
    }
    public void printResult(int a, int b) {
        super.printResult(a, b);
    }
}

public class Main {
    public static void main() {
        Add add = new Add("덧셈", "+");
        Multiply multiply = new Multiply("곱셈", "*");

        add.printResult(7, 3);
        System.out.println();
        multiply.printResult(7, 3);
        System.out.println();
        add.printResult(15, 28);
        System.out.println();
        multiply.printResult(12, 5);
    }
}
