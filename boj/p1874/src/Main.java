import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

/*
  빠른 입출력 모드로 생성!
  BAEKJOON 1874 스택 수열
  https://www.acmicpc.net/problem/1874
 */

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 코드를 작성하세요.

        int n = Integer.parseInt(br.readLine());
        int[] series = new int[n];

        for (int i = 0; i < n; i++) {
            series[i] = Integer.parseInt(br.readLine());
        }

        Deque<Integer> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        int next = 1;

        for (int num : series) {
            if (next <= num) {
                while (next <= num) {
                    stack.addLast(next);
                    sb.append("+\n");
                    next++;
                }
                stack.removeLast();
                sb.append("-\n");
            } else if (stack.peekLast() == num) {
                stack.removeLast();
                sb.append("-\n");
            } else if (stack.peekLast() != num) {
                sb = new StringBuilder();
                sb.append("NO");
                break;
            }
        }

        System.out.println(sb);
    }
}
