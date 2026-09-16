package pack02;

class Person {
    public void print() {
        System.out.println("개인");
    }

    void print(String a, String b) {
        System.out.println(a + b);
    }
}

class Student {
    public void clap() {
        System.out.println("박수");
    }
}

class StudentGrade extends Student {
    public void clap() {
        System.out.println("학생이 clap을 한다.");
    }
}

public class OverlodingNOverriding {
    public static void main(String[] args) {
        StudentGrade studentGrade = new StudentGrade();
        studentGrade.clap();
        Person person = new Person();
        person.print("앞 ", "뒤");
    }
}
