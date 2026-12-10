import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
  빠른 입출력 모드로 생성!
  BAEKJOON 2805 나무 자르기
  https://www.acmicpc.net/problem/2805
 */

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 코드를 작성하세요.
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        long M = Long.parseLong(st.nextToken());

        long[] trees = new long[N];

        st = new StringTokenizer(br.readLine());
        long max = Long.MIN_VALUE;
        for (int i = 0; i < N; i++) {
            trees[i] = Long.parseLong(st.nextToken());

            max = Math.max(max, trees[i]);
        }

        long a = 0;
        long b = max;
        long mid = (a + b) / 2;
        while (a <= b) {
            long logSum = 0;
            for (long tree : trees) {
                logSum += Math.max(tree - mid, 0);
            }

            if (logSum >= M) {
                a = mid + 1;
            } else {
                b = mid - 1;
            }

            mid = (a + b) / 2;
        }

        System.out.println(mid);
    }
}
