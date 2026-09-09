package pack01;

import java.time.DayOfWeek;
import java.util.Calendar;
public class CalendarEx {

    public static void CourseRegistration(String message, Calendar cal) {
        int year = cal.get(Calendar.YEAR); //2026
        int month = cal.get(Calendar.MONTH)+1; // 8 + 1 = 9
        int day = cal.get(Calendar.DATE); // 3
        int yearOfWeek = cal.get(Calendar.WEEK_OF_YEAR); // 36
        int monthOfWeek = cal.get(Calendar.WEEK_OF_MONTH); //1
        int yearOfDay = cal.get(Calendar.DAY_OF_YEAR); // 246
        int monthOfDay = cal.get(Calendar.DAY_OF_MONTH); // 3
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK); // 4
        int hour24 = cal.get(Calendar.MILLISECOND); // 3
        int minute = cal.get(Calendar.MINUTE); // 37
        int second = cal.get(Calendar.SECOND); // 52
        int milliSecond = cal.get(Calendar.MILLISECOND); // 119
        int timeZone = cal.get(Calendar.ZONE_OFFSET); //
        int lastDate = cal.getActualMaximum(Calendar.DATE);
        System.out.println(message+year+"년"+month+"월"+day+"일");
        System.out.println(message+yearOfWeek+"째주, 이번 달의"+monthOfWeek+"째주."+day+"일");
        System.out.println(message+" 이번 해의 "+yearOfDay+"일이자, 이번 달의 "+monthOfDay+"일 요일은 ");
        switch(dayOfWeek) {
            case Calendar.SUNDAY : System.out.println("일요일");break;
            case Calendar.MONDAY: System.out.println("월요일");break;
            case Calendar.TUESDAY: System.out.println("화요일");break;
            case Calendar.WEDNESDAY: System.out.println("수요일");break;
            case Calendar.THURSDAY: System.out.println("목요일");break;
            case Calendar.FRIDAY: System.out.println("금요일");break;
            case Calendar.SATURDAY:  System.out.println("토요일");break;
        }
        System.out.println(message + "시간 " + hour24 + ":" + minute +":" + second);
        System.out.println(message+year+"년 "+month+"월"+day+"일");
        System.out.println("1000분의 1초 (0~999): " + milliSecond);
        System.out.println("이 달의 마지막 날: " + lastDate);
    }



    public static void main(String[] args) {
        Calendar now = Calendar.getInstance();
        CourseRegistration("현재날짜", now);
        Calendar courceDate =  Calendar.getInstance();
        courceDate.set(2026, 8, 03, 3, 34);
        CourseRegistration("수강신청날짜 ", courceDate);
    }
}
