//1211 이윤재
package 방학숙제.Compare_1211;

abstract class Compare {
    private String name;
    private String word;

    public Compare(String name, String word) {
        this.name = name;
        this.word = word;
    }

    abstract int select(int a , int b);
    void printResult(int a, int b) {
        System.out.println("비교 : " + name);
        System.out.print("결과 : " + word);
    }

}

class Max extends Compare {
    public Max(String name, String word) {
      super(name, word);
    }
    public int select(int a, int b) {
        if (a > b)
            return a;
        else return b;
    }

    void printResult(int a, int b) {
        super.printResult(a, b);
        System.out.println("(" + a + ", " + b + ") = " + select(a, b));
    }

}

class Min extends Compare {
    public Min(String name, String word) {
        super(name, word);
    }
    public int select(int a, int b) {
        if (b < a)
            return b;
        else return a;
    }

    void printResult(int a, int b) {
        super.printResult(a, b);
        System.out.println("(" + a + ", " + b + ") = " + select(a, b));
    }

}



public class Main {
    public static void main() {
        Max max = new Max("최댓값", "max");
        Min min = new Min("최솟값", "min");

        max.printResult(7, 3);
        System.out.println();
        min.printResult(7, 3);
        System.out.println();
        max.printResult(15, 28);
        System.out.println();
        min.printResult(12, 5);
    }
}
