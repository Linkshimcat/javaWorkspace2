//1211 이윤재
package Shop_1211;

enum Membership {
    BASIC("일반", 0), SILVER("실버", 5), GOLD("골드", 10);

    private String label;
    private int discountRate;

    Membership(String label, int discountRate) {
        this.label = label;
        this.discountRate = discountRate;
    }

    public String getLabel() {
        return label;
    }

    public int getDiscountRate() {
        return discountRate;
    }

    public int getPayment(int price) {
        return price - price * discountRate / 100;
    }

}

public class Main {
    static void main() {
        for (Membership m : Membership.values()) {
            System.out.println(m.getLabel() + " : 할인 " + m.getDiscountRate() + "%");
        }
        System.out.println();

        Membership member = Membership.valueOf("GOLD");
        int price = 50000;
        System.out.println("등급 : " + member.getLabel());
        System.out.println("상품 가격 : " + price + "원");
        System.out.println("결제 금액 : " + member.getPayment(price) + "원");

    }
}
