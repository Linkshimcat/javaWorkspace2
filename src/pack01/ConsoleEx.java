package pack01;

import java.io.Console;

public class ConsoleEx {
    public static void main(String[] args) {
        Console console = System.console();

        System.out.print("아이디: ");
        String id = console.readLine();
        System.out.println("패스워드: ");
        char[] charPass = console.readPassword();
        String pwd = new String(charPass);
        System.out.println("-----------------");
        System.out.println(id);
        System.out.println(pwd);
    }

}
