package pack02.UpDownCasting;

class Product {
    String name;
    String color;
    public Product(String name, String color) {
        this.name = name;
        this.color = color;
    }
    public void getBuy() {
        System.out.println("물건을 삽니다");
    }
}

class Shoes extends Product {
    int price;
    public Shoes(String name, String color, int price) {
        super(name, color);
        this.price = price;
    }
    public void getBuy() {
        System.out.println("운동화를 삽니다");
    }

    public void getPay() {
        System.out.println("돈을 지불합니다");
    }

}


public class ProductExtends {
    public static void main(String[] args) {
        Shoes myShoes = new Shoes("운동회", "white", 5000);
        Product product = myShoes;
        product.getBuy();
        myShoes.getBuy();
//        product.getPay(); 오류
        myShoes.getPay();
    }
}
