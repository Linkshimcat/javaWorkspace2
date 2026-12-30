//1211 이윤재
package Academy_1211;

class Course {
    private String name;
    private int basicFee;
    public Course(String name, int basicFee) {
        this.name = name;
        this.basicFee = basicFee;
    }

    public int getFee() {
        return basicFee;
    }

    public void printInfo() {
        System.out.println("<<COURSE>>");
        System.out.println("강좌명 : " + name);
        System.out.println("기본료 : " + basicFee + "원");
    }
}

class SpecialCourse extends Course {
    private int extraHours;
    private int discountRate;
    public SpecialCourse(String name, int basicFee, int extraHours, int discountRate) {
       super(name, basicFee);
       this.extraHours = extraHours;
       this.discountRate = discountRate;
    }

    public int getFee() { // 좀 있다가 할인 적용학;
        int addClassTime = extraHours * 2000;
        int total = super.getFee() + addClassTime;
        int discount = total * discountRate / 100;
        return total - discount;
    }

    public void printInfo() {
        super.printInfo();
        System.out.println("추가 시간 : " + extraHours + "시간");
        System.out.println("할인율 : " + discountRate + "%");
        System.out.println("월 수강료 : " + getFee() + "원");
    }

}

public class Main {
    public static void main() {
        SpecialCourse c1  = new SpecialCourse("자바 기초반", 80000, 4, 10);
        SpecialCourse c2  = new SpecialCourse("파이썬 심화반", 100000, 6, 5);
        SpecialCourse c3  = new SpecialCourse("웹 프로그래밍반", 120000, 10, 20);

        c1.printInfo();
        System.out.println();
        c2.printInfo();
        System.out.println();
        c3.printInfo();
    }
}
