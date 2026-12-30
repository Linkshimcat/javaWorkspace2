//1211 이윤재
package Shopping_1211;

interface Payable {
    int pay(int amount);
}

class CardPayment implements Payable {
    private String cardNumber;
    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    public int pay(int mount) {
        System.out.println("[카드 결제]");
        System.out.println("카드 번호: " + this.cardNumber);
        System.out.println("결제 금액: " + mount + "원");
        return mount;
    }
}

class SimplePayment implements Payable {
    private String serviceName;
    public SimplePayment(String serviceName) {
        this.serviceName = serviceName;
    }
    public int pay(int mount) {
        System.out.println("[간편 결제]");
        System.out.println("결제 서비스: " + this.serviceName);
        System.out.println("결제 금액: " + mount + "원");
        return mount;
    }
}

public class Main {
    public static void main() {
        CardPayment card = new CardPayment("123456");
        SimplePayment simple = new SimplePayment("네이버페이");

        card.pay(50000);
        System.out.println();
        simple.pay(30000);


    }
}
