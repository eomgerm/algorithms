import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/*
  빠른 입출력 모드로 생성!
  BAEKJOON 15686 치킨 배달
  https://www.acmicpc.net/problem/15686
 */

public class Main {
    static int N, M;
    static int[][] map;
    static List<int[]> houses;
    static List<int[]> chickens;
    static int answer;
    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 코드를 작성하세요.

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        map = new int[N][N];
        houses = new ArrayList<>();
        chickens = new ArrayList<>();
        for (int r = 0; r < N; r++) {
            st = new StringTokenizer(br.readLine());
            for (int c = 0; c < N; c++) {
                map[r][c] = Integer.parseInt(st.nextToken());
                if (map[r][c] == 1) {
                    houses.add(new int[] {r, c});
                } else if (map[r][c] == 2) {
                    chickens.add(new int[] {r, c});
                }
            }
        }

        answer = Integer.MAX_VALUE;
        solve(0, 0, M, new int[M]);

        System.out.println(answer);
    }

    static void solve(int start, int cnt, int m, int[] selected) {
        if (cnt == m) {
            int cd = 0;
            for (int[] h : houses) {
                int min = Integer.MAX_VALUE;
                for (int i : selected) {
                    min = Math.min(min, Math.abs(h[0] - chickens.get(i)[0]) + Math.abs(h[1] - chickens.get(i)[1]));
                }

                cd += min;
            }

            answer = Math.min(answer, cd);

            return;
        }

        for (int i = start; i < chickens.size(); i++) {
            selected[cnt] = i;
            solve(i + 1, cnt + 1, m, selected);
        }
    }
}
