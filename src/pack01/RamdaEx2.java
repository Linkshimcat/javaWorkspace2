package pack01;
@FunctionalInterface
interface RamdaFunc2 {
    int max(int a, int b);
}
public class RamdaEx2 {
    public static void main(String[] args) {
        RamdaFunc2 rdfc = (int a, int b) -> a>b ? a:b;
        System.out.println(rdfc.max(10 , 20));
    }
}
