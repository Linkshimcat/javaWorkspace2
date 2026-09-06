package HomeWork;

import java.util.*;

public class StringTokenizerEx2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("공백을 포함해서 점수 입력");
        String input = sc.nextLine();

        StringTokenizer st = new StringTokenizer(input, " ");

        int count = st.countTokens();
        int[] scores = new int[count];

        int sum = 0;

        int index = 0;
        while (st.hasMoreTokens()) {
            scores[index] = Integer.parseInt(st.nextToken());
            sum += scores[index];
            index++;
        }

        Arrays.sort(scores);

        System.out.println("오름차순 정렬");
        for (int score : scores) {
            System.out.print(score + " ");
        }
        System.out.println();

        int max = scores[scores.length - 1];
        int avg = sum / count;
        System.out.println("최댓값 : " + max);
        System.out.println("총점 : " + sum + ", 평균 : " + avg);
    }
}

//87 88 78 98 66