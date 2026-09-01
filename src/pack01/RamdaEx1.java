package pack01;
@FunctionalInterface
interface RamdaFunc {
    public void funcA();
}

public class RamdaEx1 {
    public static void main(String[] args) {
        RamdaFunc rdfc;
        rdfc = () -> {
            System.out.println("한국고등학교는");
        };
        rdfc.funcA();
        rdfc = () -> {
            System.out.println("IT 학교입니다.");
        };
        rdfc.funcA();
    }
}
