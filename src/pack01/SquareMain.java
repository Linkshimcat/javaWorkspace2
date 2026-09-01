package pack01;
import java.util.Scanner;
@FunctionalInterface
interface message {
    String send(String num);
}
public class SquareMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        message msg = (m) -> {
            return m;
        };
        System.out.println(msg.send(sc.nextLine() + "님 안녕하세요!"));
    }
}
