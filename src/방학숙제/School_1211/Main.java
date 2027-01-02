//1211 이윤재
package 방학숙제.School_1211;

import java.util.ArrayList;
import java.util.Scanner;

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void printInfo() {
        System.out.print("이름 :"  + name);
        System.out.println("("  + age + "세)");
    }
}

class Student extends Person {
    private int grade;
    public Student(String name, int age, int grade) {
        super(name, age);
        this.grade = grade;
    }

    @Override
    public void printInfo() {
        System.out.println("<<STUDENT>>");
        super.printInfo();
        System.out.println("학년 : " + grade + "학년");
    }
}

class Teacher extends Person {
    private String subject;

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    public void printInfo() {
        System.out.println("<<TEACHER>>");
        super.printInfo();
        System.out.println("담당 과목 : " + subject);
    }
}

public class Main {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Person> person = new ArrayList<>();
        int student = 0;
        int teacher = 0;

        while(true) {
            System.out.print("구분(S : STUDENT, T :  TEACHER) : ");
            String inputInfo = sc.next();
            sc.nextLine();

            if (inputInfo.equals("S")) {
                System.out.print("이름 : ");
                String name = sc.nextLine();
                System.out.print("나이 : ");
                int age = sc.nextInt();
                System.out.print("학년 : ");
                int grade = sc.nextInt();
                student++;
                person.add(new Student(name, age, grade));
            }
            else if (inputInfo.equals("T")) {
                System.out.print("이름 : ");
                String name = sc.nextLine();
                System.out.print("나이 : ");
                int age = sc.nextInt();
                System.out.print("담당 과목 : ");
                String subject = sc.next();
                teacher++;
                person.add(new Teacher(name, age, subject));
            } else {
                System.out.println("<<등록 목록>>");
                for (Person person1 : person) {
                    person1.printInfo();
                }
                System.out.println();
                System.out.println("<<통계>>");
                System.out.println("총 : " + person.size());
                System.out.println("학생 : " + student);
                System.out.println("교사 : " + teacher);
                break;
            }


        }

    }
}
