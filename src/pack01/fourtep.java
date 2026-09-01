package pack01;

@FunctionalInterface
interface tmps {
    int fors(int a, int b);
}

    public class fourtep {
        public static void main(String[] args) {
            tmps plus = (int a, int b) ->  a + b;
            tmps minus = (int a, int b) ->  a - b;
            tmps times = (int a, int b) ->  a * b;
            tmps divid = (int a, int b) ->  a / b;
            System.out.println(plus.fors(2, 2));
            System.out.println(minus.fors(2, 2));
            System.out.println(times.fors(2, 2));
            System.out.println(divid.fors(2, 2));
        }
    }
