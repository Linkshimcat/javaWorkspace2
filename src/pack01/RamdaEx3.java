package pack01;
@FunctionalInterface
interface Ramdafunc3 {int max(int a, int b);}
public class RamdaEx3 {
    public static void main(String[] args) {
        Ramdafunc3 rf = new Ramdafunc3() {
            public int max(int a, int b) {
                return a > b? a:b;
            }
        };
        int maxNum1 = rf.max(123, 567);
        System.out.print("큰 값은:" + maxNum1 + " ");
        rf = (a, b) -> {return a>b ? a:b;};
        int maxNum2 = rf.max(123, 567);
        System.out.print("큰 값은:" + maxNum2 + " ");
        rf = (a, b) -> a>b ? a:b;
        int maxNum3 = rf.max(123, 567);
        System.out.print("큰 값은:" + maxNum3 + " ");
    }
}
