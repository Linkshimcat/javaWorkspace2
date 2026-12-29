//1211 이윤재
package Telecome_1211;

class Plan {
    private String name;
    private int basicFee;

    public Plan(String name, int basicFee) {
        this.name = name;
        this.basicFee = basicFee;
    }

    public int getFee() {
        return basicFee;
    }

    public void printInfo() {
        System.out.println("요금제: " + name);
        System.out.println("기본요금: " + basicFee);
    }

}

class DataPlan extends Plan {
    private int extraData;
    private int discountRate;
    public DataPlan(String name, int basicFee, int extraData, int discountRate) {
        super(name, basicFee);
        this.extraData = extraData;
        this.discountRate = discountRate;
    }
    public int getFee() {
        int plusData = extraData * 1000;
        int before = super.getFee() + plusData;
        int Discount = before * discountRate / 100;
        return before - Discount;

    }

    public void printInfo() {
        System.out.println("<<DATA PLAN>>");
        super.printInfo();
        System.out.println("추가 데이터: " +  extraData + "GB");
        System.out.println("할인율: " +  discountRate + "%");
        System.out.println("월 납부액: " + getFee() + "원");
    }
}

public class Main {
    public static void main() {
        DataPlan p1 = new DataPlan("5G 라이트", 35000, 3, 10);
        DataPlan p2 = new DataPlan("LTE 스탠다드", 29000, 5, 5);
        DataPlan p3 = new DataPlan("5G 프리미엄", 55000, 10, 20);

        p1.printInfo();
        System.out.println();
        p2.printInfo();
        System.out.println();
        p3.printInfo();
        System.out.println();
    }
}
