import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

/*
  빠른 입출력 모드로 생성!
  BAEKJOON 1931 회의실 배정
  https://www.acmicpc.net/problem/1931
 */

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 코드를 작성하세요.

        int N = Integer.parseInt(br.readLine());
        List<int[]> meetings = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int[] meeting = new int[2];
            meeting[0] = Integer.parseInt(st.nextToken());
            meeting[1] = Integer.parseInt(st.nextToken());

            meetings.add(meeting);
        }

        meetings.sort(Comparator.<int[]>comparingInt((meeting) -> meeting[1]).thenComparingInt((meeting) -> meeting[0]));

        int answer = 1;
        int[] curM = meetings.get(0);
        for (int i = 1; i < N; i++) {
            int[] next = meetings.get(i);
            if (curM[1] <= next[0]) {
                curM = next;
                answer++;
            }
        }

        System.out.println(answer);
    }
}
