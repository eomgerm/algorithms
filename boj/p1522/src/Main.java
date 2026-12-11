import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
  빠른 입출력 모드로 생성!
  BAEKJOON 1522 문자열 교환
  https://www.acmicpc.net/problem/1522
 */

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 코드를 작성하세요.
        String s = br.readLine();
        int aCnt = 0;
        int len = s.length();
        for (char c : s.toCharArray()) {
            if (c == 'a') aCnt++;
        }

        s += s;
        int bCnt = 0;
        for (int i = 0; i < aCnt; i++) {
            if (s.charAt(i) == 'b') bCnt++;
        }
        int answer = bCnt;


        for (int i = 1; i < len; i++) {
            if (s.charAt(i - 1) == 'b') bCnt--;
            if (s.charAt(i + aCnt - 1) == 'b') bCnt++;
            answer = Math.min(answer, bCnt);
        }

        System.out.println(answer);
    }
}
