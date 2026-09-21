package HomeWork;

abstract class School {
    public abstract void go();
    public void message(String grade) {
        System.out.println("I am in the " + grade + "grade");
    }
}

class m_School extends School {
    public void go() {
        System.out.println("I'm a middle school student");
    }
    public void message(String grade) {
        System.out.println("I am in the " + grade + " grade");
    }
}

class h_School extends School {
    public void go() {
        System.out.println("I'm a high school student");
    }
    public void message(String grade) {
        System.out.println("I am in the " + grade + " grade");
    }
}


public class Self_Test1 {
    public static void main(String[] args) {
        School middle = new m_School();
        middle.go();
        middle.message("second");
        School high = new m_School();
        high.go();
        high.message("first");
    }
}
