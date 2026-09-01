package pack01;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
//@FunctionalInterface


public class SortMain {
    public static void main(String[] args) {
        Integer[] numbers = {3, 4, 2, 6 ,7};
        Arrays.sort(numbers, (a, b) -> a - b); // 람다식 오름차순
        Arrays.sort(numbers, (a, b) -> b - a); // 람다식 내림차순
        Arrays.toString(numbers);
        System.out.println(Arrays.toString(numbers));

    /*  내림 차순 메서드 (코테 풀때 유용함)
        Arrays.sort(numbers, Collections.reverseOrder());
        System.out.println(Arrays.toString(numbers));*/

    }
}
