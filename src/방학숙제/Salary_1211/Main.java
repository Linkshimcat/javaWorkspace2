//1211 이윤재
package Salary_1211;

class Employee {
    private String name;
    private int basicSalary;
    public Employee(String name, int basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }
    public int getSalary() {
        return basicSalary;
    }
    public void printInfo() {
        System.out.println("<<월 급여액>>");
        System.out.println("직원명 : " + name);
        System.out.println("기본급 : " + basicSalary + "원");
    }
}

class Manager extends Employee {
    private int salesCount;
    private int bonusRate;
    public Manager(String name, int basicSalary, int salesCount, int bonusRate) {
        super(name, basicSalary);
        this.salesCount = salesCount;
        this.bonusRate = bonusRate;
    }

    public int getSalary() {
        int plusSalesCount = salesCount * 10000;
        int total = super.getSalary() + plusSalesCount;
        int bounsD = total * bonusRate / 100;
        return total + bounsD;

    }

    public void printInfo() {
       super.printInfo();
       System.out.println("영업 건수 : " + salesCount + "건");
       System.out.println("보너스율 : " + bonusRate + "%");
       System.out.println("월 급여액 : " + getSalary() + "원");
    }

}

public class Main {
    public static void main() {
        Manager p1 = new Manager("홍길동", 3500000, 13, 10);
        Manager p2 = new Manager("이미림", 2900000, 15, 5);
        Manager p3 = new Manager("김마이", 5500000, 20, 20);

        p1.printInfo();
        System.out.println();
        p2.printInfo();
        System.out.println();
        p3.printInfo();
    }
}
