package pack01;
@FunctionalInterface
interface check {
    void check(int n);
}

public class CheckMain {
    public static void main(String[] args) {
        check ck = n -> {
            if(n % 2 == 0) {
                System.out.println(n + "은 작수");
            } else {
                System.out.println(n + "은 홀수");
            }
        };
        ck.check(70);
    }
}
