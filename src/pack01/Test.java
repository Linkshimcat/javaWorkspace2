package pack01;

class Student implements Cloneable{
    int no;
    String name;

    Student(int no, String name) {
        this.no = no;
        this.name = name;
    }

    public Object clone() {
        try {
            return super.clone();
        }catch(CloneNotSupportedException e) {
            System.out.println("에러 발생");
            return null;
        }

    }

    public String toString() { // toString을 쓰기위해 public 쓰기.
        return (no + " " + name);
    }

}

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student(1212, "이윤재");
        Student s2 = s1; //shallowcopy 얕은 복사
        Student s3 = (Student) s1.clone(); //decopy
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        s1.no = 5678;
        s1.name = "개나리";
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        s2.no = 9012;
        s2.name = "진달래";
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }
}
