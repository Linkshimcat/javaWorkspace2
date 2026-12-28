package Interface;

abstract class Employee {
    String id;
    String name;
    int salary;
    void receiveSalary() {
        System.out.println("급여를 받습니다.");
    }


}

interface Bonus {
    void receiveBonus();
}

interface StockOption{
    void receiveStockOption();
}

class GeneralEmployee extends Employee {

}

class BonusEmployee extends Employee implements Bonus {
    public void receiveBonus() {

    }
}

/*
class StockOptionEmployee extends Employee implements Bonus {
    public void receiveStockOption() {

    }
}
 */

class SpecialEmployee extends Employee implements StockOption, Bonus {
    public void receiveBonus() {

    }
    public void receiveStockOption() {

    }
}

public class EmployeeMain {

}
