package HomeWork;
import java.util.GregorianCalendar;
import java.util.Calendar;
public class GregorianCalendarClass {
    public static void main(String[] args) {
        GregorianCalendar gcal = new GregorianCalendar();
        int status = gcal.get(Calendar.AM_PM);
        if (status == Calendar.AM) {
            System.out.println("오전");
        } else {
            System.out.println("오후");
        }


    }
}
