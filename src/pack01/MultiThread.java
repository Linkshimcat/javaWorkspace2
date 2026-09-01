package pack01;

class TestThread2 extends Thread {
    StringBuffer sb;
    TestThread2(StringBuffer sb) {
        this.sb = sb;
    }
    @Override
    public void run() {
        for (int i = 0; i < 10000; i++) {
            sb.append("A");
        }
    }
}

public class MultiThread {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        Thread t1 = new TestThread2(sb);
        Thread t2 = new TestThread2(sb);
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
