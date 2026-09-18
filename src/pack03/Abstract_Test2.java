package pack03;

abstract class Person {
    String name;
    int salary;
    public Person(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
    public abstract void work();
}

class Developer extends Person {
    String language;
    public Developer(String name, int salary, String language) {
        super(name, salary);
        this.language = language;
    }
    public void work() {
        System.out.println("자바 프로그램을 개발하다.");
    }
}

public class Abstract_Test2 {
    public static void main(String[] args) {
        Developer developer = new Developer("Mike", 5000, "자바");
        System.out.println("이름은: " + developer.name);
        System.out.println("연봉은: " + developer.salary);
        System.out.println("사용 언어는: " + developer.language);
        developer.work();
    }
}
