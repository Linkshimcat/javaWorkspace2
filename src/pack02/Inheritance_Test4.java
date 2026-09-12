package pack02;

class Book {
    private String title;
    public void price(int price) {
        System.out.println("책의 가격은 " + price + "입니다");
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

class Novel extends Book {}

public class Inheritance_Test4 {
    public static void main(String[] args) {
        Novel novel = new Novel();
//        novel.setTitle("태백산맥");
        novel.price(1000);
    }
}
