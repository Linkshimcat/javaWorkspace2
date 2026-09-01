package pack01;

public class StringTest {
    public static void main(String[] args) {
        String s1 = "Happy";
        String s2 = "Meister";
        String s3 = "Happy";
        System.out.println(System.identityHashCode(s1));
        System.out.println(System.identityHashCode(s2));
        System.out.println(System.identityHashCode(s3));
        String s4 = new String("Happy");
        String s5 = new String("Meister");
        String s6 = new String("Happy");
        System.out.println(s4.hashCode());
        System.out.println(s5.hashCode());
        System.out.println(s6.hashCode());

    }
}
