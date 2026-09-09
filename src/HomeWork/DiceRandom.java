package HomeWork;

import java.util.Random;
public class DiceRandom {
    public static void main(String[] args) {
        Random random = new Random();
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            int dice = random.nextInt(6) + 1;
            System.out.println("주사위 눈: " + dice);
            if (dice == 1) {
                sum += 300;
            } else if (dice == 2) {
                sum += 500;
            } else if (dice == 3) {
                sum += 800;
            } else if (dice == 4) {
                sum += 900;
            }
            else if (dice == 5) {
                sum += 1000;
            } else {
                sum += 1500;
            }
        }
        System.out.println("전체 금액: " + sum);
    }
}
