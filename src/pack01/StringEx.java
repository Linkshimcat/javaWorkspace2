package pack01;

public class StringEx {
    public static void main(String[] args) {
        String a = new String(" Happy HiSchool ");
        String b = new String("IT&Meister");
        String c = new String("IT&Meister");
        String jumin = new String("990125-3852333");

        System.out.println(a.charAt(7));
        System.out.println("b==c : " + (b==c) );
        System.out.println("b.equals(c)=" + b.equals(c));
        byte[] bytes1 = b.getBytes();
        for (int i = 0; i < bytes1.length; i++) {
            System.out.println((char)bytes1[i]+" ");
            System.out.println("\nb문자열 중에서 '" + "Meister 문자열의 시작 위치: " + b.indexOf("Meister"));
            if (b.indexOf("&") != -1) {
                System.out.println("b 문자열에 &이 포함됨");
            } else {
                System.out.println("b문자열에 &이 없음");
            }
        }
        System.out.println("\n" + a + "의 길이는 " + a.length());
        b = b.replace("&Meister", " Artificial Intelligence");
        System.out.println(b);
        System.out.println(jumin.substring(0, 6));
        System.out.println(jumin.substring(7));
        System.out.println(a.toLowerCase());
        System.out.println(a.toUpperCase());
        System.out.println(a.contains("&"));
        a = a.trim();
        System.out.println(a);
        a = a.concat(b);
        System.out.println(a);
        String s[] = c.split("&");
        for (int i = 0; i < s.length; i++) {
            System.out.println("s[" + i + "]=" + s[i]);
        }
    }
}
