package pack01;
import java.util.GregorianCalendar;

public class ObjectCloneEx {
    public static void main(String[] args) {
        GregorianCalendar cal1 = new GregorianCalendar(2024, 07, 07);
        GregorianCalendar cal2 = (GregorianCalendar)cal1.clone();
        System.out.printf("%tF %n", cal1);
        System.out.printf("%tF %n", cal2);
        System.out.println(System.identityHashCode(cal1));
        System.out.println(System.identityHashCode(cal2));
    }

}
