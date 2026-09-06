package pack01;

public class StringBuilderEx {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Happy Meister");
        System.out.println(sb);
        sb.replace(6, 13, "AI_School");
        System.out.println(sb);
    }
}
