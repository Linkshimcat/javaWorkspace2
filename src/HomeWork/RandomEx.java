package HomeWork;

import java.util.Scanner;
import java.util.Random;
public class RandomEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int hun = random.nextInt(100) + 1;
        while(true) {
            System.out.print("1부터 100까지 랜덤 수 입력: ");
            int input = sc.nextInt();
            if (hun == input) {
                System.out.println(hun + " 을 맞췄어요!");
                break;
            }
        }
    }
}
