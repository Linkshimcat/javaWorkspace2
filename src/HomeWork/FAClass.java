package HomeWork;

abstract class Fruits {
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    abstract void buy();
    abstract int getPay();
}

class Apple extends Fruits {
   int cnt;
   int price;

   public Apple(int cnt , int price) {
       setName("사과");
       this.cnt = cnt;
       this.price = price;
   }
   public void buy() {
       System.out.println(getName() + "를 삽니다" +
               "\n" + "총 합계는 " + getPay() + "입니다");
   }
   public int getPay() {
     return cnt * price;
   }
}

class Mango extends Fruits {
    int cnt;
    int price;

    public Mango(int cnt , int price) {
        setName("망고");
        this.cnt = cnt;
        this.price = price;
    }
    public void buy() {
        System.out.println(getName() + "를 삽니다" +
                "\n" + "총 합계는 " + getPay() + "입니다");
    }
    public int getPay() {
        return cnt * price;
    }
}


public class FAClass {
    public static void main(String[] args) {
        Fruits apple = new Apple( 2, 1500);
//        apple.setName("사과");
        apple.buy();
    }
}
