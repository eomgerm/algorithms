import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

/*
  빠른 입출력 모드로 생성!
  BAEKJOON 2178 미로 탐색
  https://www.acmicpc.net/problem/2178
 */

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 코드를 작성하세요.

        StringTokenizer st = new StringTokenizer(br.readLine());
        int R = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        int[][] map = new int[R][C];
        for (int r = 0; r < R; r++) {
            String row = br.readLine();
            for (int c = 0; c < C; c++) {
                map[r][c] = row.charAt(c) - '0';
            }
        }


        Deque<int[]> queue = new ArrayDeque<>();
        int[][] dist = new int[R][C];
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};

        queue.addLast(new int[] {0, 0});
        dist[0][0] = 1;

        while (!queue.isEmpty()) {
            int[] c = queue.removeFirst();
            int cr = c[0];
            int cc = c[1];

            for (int i = 0; i < 4; i++) {
                int nr = cr + dr[i];
                int nc = cc + dc[i];

                if (nr < 0 || nr >= R || nc < 0 || nc >= C) continue;
                if (dist[nr][nc] != 0) continue;
                if (map[nr][nc] != 1) continue;

                queue.add(new int[] {nr, nc});
                dist[nr][nc] = dist[cr][cc] + 1;
            }
        }

        System.out.println(dist[R - 1][C - 1]);
    }
}
