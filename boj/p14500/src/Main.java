import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

/*
  빠른 입출력 모드로 생성!
  BAEKJOON 14500 테트로미노
  https://www.acmicpc.net/problem/14500
 */

public class Main {
    static int[][][] shapes = {
        {{0, 0}, {0, 1}, {0, 2}, {0, 3}},
        {{0, 0}, {0, 1}, {1, 0}, {1, 1}},
        {{0, 0}, {1, 0}, {2, 0}, {2, 1}},
        {{0, 0}, {1, 0}, {1, 1}, {2, 1}},
        {{0, 0}, {0, 1}, {0, 2}, {1, 1}}
    };
    static int R, C;
    static int[][] map;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 코드를 작성하세요.
        StringTokenizer st = new StringTokenizer(br.readLine());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        int[][] map = new int[R][C];
        for (int r = 0; r < R; r++) {
            st = new StringTokenizer(br.readLine());
            for (int c = 0; c < C; c++) {
                map[r][c] = Integer.parseInt(st.nextToken());
            }
        }

        List<int[][]> allShapes = generateShapes();
        int answer = Integer.MIN_VALUE;
        for (int sr = 0; sr < R; sr++) {
            for (int sc = 0; sc < C; sc++) {
                for (int[][] shape : allShapes) {
                    int sum = 0;
                    for (int[] p : shape) {
                        int r = sr + p[0];
                        int c = sc + p[1];

                        if (r < 0 || r >= R || c < 0 || c >= C) continue;

                        sum += map[r][c];
                    }

                    answer = Math.max(answer, sum);
                }
            }
        }

        System.out.println(answer);
    }

    static int[][] rotate(int[][] shape) {
        int[][] result = new int[4][2];

        for (int i = 0; i < 4; i++) {
            result[i][0] = shape[i][1];
            result[i][1] = -shape[i][0];
        }

        return result;
    }

    static int[][] flip(int[][] shape) {
        int[][] result = new int[4][2];

        for (int i = 0; i < 4; i++) {
            result[i][0] = shape[i][0];
            result[i][1] = -shape[i][1];
        }

        return result;
    }

    static void normalize(int[][] shape) {
        int minR = Integer.MAX_VALUE;
        int minC = Integer.MAX_VALUE;

        for (int[] p : shape) {
            minR = Math.min(minR, p[0]);
            minC = Math.min(minC, p[1]);
        }

        for (int[] p : shape) {
            p[0] -= minR;
            p[1] -= minC;
        }

        Arrays.sort(shape, Comparator.comparingInt((int[] p) -> p[0]).thenComparingInt((p) -> p[1]));
    }

    static List<int[][]> generateShapes() {
        List<int[][]> result = new ArrayList<>();
        Set<String> seen = new HashSet<>();

        for (int[][] base : shapes) {
            int[][] shape = base;

            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 4; j++) {
                    normalize(shape);

                    if (seen.add(Arrays.deepToString(shape))) {
                        result.add(shape);
                    }

                    shape = rotate(shape);
                }
                shape = flip(shape);
            }
        }

        return result;
    }
}
