package pack02;

class Father {
//    멤버 변수 2개
//    메소드 2개
}

class Daughter extends Father {
    String grade;
}


public class Inheritance_Test2 {
    public static void main(String[] args) {
        Daughter daughter = new Daughter();
//        daughter.age = 17;
        daughter.grade = "1";
//        System.out.println("나이는: " + daughter.age);
        System.out.println("학년은: " + daughter.grade);
//        daughter.eat();
    }
}

