package com.section;

public class Second {
    public static void main(String[] args) {
        //객체 만들기
        Parent papa = new Parent(); // 아버지 클래스 객체 생성
        System.out.println("papa money: " + papa.getMoney());


        Child son = new Child();
        System.out.println("son money: " + son.getMoney());
//        클래스 함수 실행
        papa.play(); // 아버지 play 함수 호출
        son.play(); // 아들 play 함수 호출
    }
}
// 아버지 클래스
class Parent{
    int money;

    public Parent() { // <- 생성자
        money = 100;
    }

    public int getMoney() {
        return money;
    }
    public void setMoney(int money) {
        this.money = money;
    }

    public void play() {
        System.out.println("낚시하러 가자.");
    }
}


// 자식 클래스 (Parent가 자식 클래스에게 상속함)
class Child extends Parent { // extends는 상속이라는 뜻.
    public void play() {
        System.out.println("리그오브 레전드 하러 가자");
    }
}

// 오버로딩은 이름이 똑같고 매게변수가 다르다. (타입 또는 개수가 다르다)
