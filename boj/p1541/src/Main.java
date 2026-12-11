import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
  빠른 입출력 모드로 생성!
  BAEKJOON 1541 잃어버린 괄호
  https://www.acmicpc.net/problem/1541
 */

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 코드를 작성하세요.
        String s = br.readLine();

        String[] split = s.split("-");

        int answer = 0;
        for (int i = 0; i < split.length; i++) {
            String str = split[i];

            String[] numbers = str.split("\\+");

            int sum = 0;
            for (String num : numbers) {
                sum += Integer.parseInt(num);
            }

            if (i == 0) answer += sum;
            else answer -= sum;

        }

        System.out.println(answer);
    }
}
