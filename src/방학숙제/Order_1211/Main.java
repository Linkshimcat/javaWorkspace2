//1211 이윤재
package Order_1211;

enum Delivery {
    STANDARD("일반배송", 3000), EXPRESS("빠른배송", 5000), DAWN("새벽배송", 7000);
    private String label;
    private int fee;
    Delivery(String label, int fee) {
        this.label = label;
        this.fee = fee;
    }

    public String getLabel() {
        return label;
    }
    public int getFee() {
        return fee;
    }

    int getTotal(int price) {
        return price + fee;
    }

}

public class Main {
    public static void main() {
        for (Delivery d : Delivery.values()) {
            System.out.println(d.getLabel() + " : 배송비 " + d.getFee() + "원");
        }
        System.out.println();

        Delivery delivery = Delivery.valueOf("EXPRESS");
        int price = 20000;
        System.out.println("배송 : " + delivery.getLabel());
        System.out.println("상품 가격 : " + price + "원");
        System.out.println("결제 금액 : " + delivery.getTotal(price) + "원");
    }
}
