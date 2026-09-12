package pack02;

class Animal {
    private String name;
    protected int leg_cnt;
    String body_color;
    public void pr() {
        System.out.println("동물이다.");
    }
}

class Dog extends Animal {

}

public class Inheritance_Test3 {
    public static void main(String[] args) {
        Dog dog = new Dog();
        //System.out.println("동물 이름: " + dog.name); 출력 결과: java: name has private access in pack02.Animal 오류 발생이 뜬다.
//      이유: Animal 멤버변수 name의 접근제어 방식은 private로 되어있음(그러면 자식클래스는 부모클래스에 접근 불가함.)
        System.out.println("다리 개수: " + dog.leg_cnt);
        System.out.println("몸통 색상: " + dog.body_color);
        dog.pr();
    }
}