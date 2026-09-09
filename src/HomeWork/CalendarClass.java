package HomeWork;

import java.util.Calendar;
public class CalendarClass {
    public static void main(String[] args) {
        Calendar cal = Calendar.getInstance();
        cal.set(2024, 7, 2, 15,0);
        int hours = cal.get(Calendar.HOUR_OF_DAY);
        System.out.println("입력한 날짜는" + cal.get(Calendar.YEAR)+"년도 "+ (cal.get(Calendar.MONTH) + 1)+"월 " + cal.get(Calendar.DATE) + "일");
        System.out.println("시간은 " + hours + "시 입니다.");

        if (hours >= 8 && hours < 9) {
            System.out.println("출근 시간입니다.");
        } else if (hours >= 9 && hours <= 18) {
            System.out.println("근무 시간입니다.");
        } else if (hours > 18 && hours <= 19) {
            System.out.println("퇴근 시간입니다.");
        } else {
            System.out.println("자유 시간입니다.");

        }
    }
}
