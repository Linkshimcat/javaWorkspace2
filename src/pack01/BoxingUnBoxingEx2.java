package pack01;

public class BoxingUnBoxingEx2 {
    public static void main(String[] args) {
        long t1 = System.currentTimeMillis();
        Long hap = 0L;
        for (long i = 0; i < 10000000; i++) {
            hap += i;
        }
        System.out.println("객체 데이터 연산: " + (System.currentTimeMillis()-t1) + " ms");
        long t2 = System.currentTimeMillis();
        long hap2 = 0L;
        for (long i = 0; i < 10000000; i++) {
            hap2 += i;
        }
        System.out.println("기본 데이터 연산: " + (System.currentTimeMillis()-t2) + " ms");
    }
}
