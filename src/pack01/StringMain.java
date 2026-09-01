package pack01;

public class StringMain {
    public static void main(String[] args) {
//        불변
        String str = new String("Hello");
        System.out.println(System.identityHashCode(str));
        str += " Java";
        System.out.println(System.identityHashCode(str));
//      가변
        StringBuilder strbu = new StringBuilder("Hello");
        System.out.println(System.identityHashCode(strbu));
        strbu.append(" Java");
        System.out.println(System.identityHashCode(strbu));

        StringBuffer strbuf = new StringBuffer("Hello");
        System.out.println(System.identityHashCode(strbuf));
        strbuf.append(" Java");
        System.out.println(System.identityHashCode(strbuf));
    }
}
