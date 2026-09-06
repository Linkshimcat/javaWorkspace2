package pack01;

public class charAtEx {
    public static void main(String[] args) {
        String[] jumin = {"123456-1235647", "234567-2345689", "234567-4567891", "345678-3478952"};
        for (String info : jumin) {
            char c = info.charAt(7);
            if (c == '1' || c == '3') {
                System.out.println(info + "는 남자");
            } else if (c == '2' || c == '4') {
                System.out.println(info + "는 여자");
            }
        }
    }
}
