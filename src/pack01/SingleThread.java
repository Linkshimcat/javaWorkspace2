package pack01;

class TestThread extends Thread {
    StringBuilder sb;
    TestThread(StringBuilder sb) {
        this.sb = sb;
    }
    @Override
    public void run() {
        for (int i = 0; i <10000; i++) {
            sb.append("A");
        }
    }
}

public class SingleThread {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        Thread t1 = new TestThread(sb);
        Thread t2 = new TestThread(sb);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("error");
        }
        System.out.println(sb.length());
    }
}
