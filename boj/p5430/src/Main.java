import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

/*
  빠른 입출력 모드로 생성!
  BAEKJOON 5430 AC
  https://www.acmicpc.net/problem/5430
 */

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 코드를 작성하세요.
        int T = Integer.parseInt(br.readLine());

        StringBuilder answer = new StringBuilder();
        for (int t = 0; t < T; t++) {
            String p = br.readLine();
            int n = Integer.parseInt(br.readLine());
            String[] numsStr = br.readLine().replace("[", "").replace("]", "").split(",");

            Deque<Integer> numbers = new ArrayDeque<>();
            if (n != 0) {
                for (String num : numsStr) {
                    numbers.addLast(Integer.parseInt(num));
                }
            }

            boolean head = true;
            boolean error = false;
            for (char op : p.toCharArray()) {
                if (op == 'R') head = !head;
                else {
                    if (numbers.isEmpty()) {
                        error = true;
                        break;
                    }
                    if (head) {
                        numbers.removeFirst();
                    } else {
                        numbers.removeLast();
                    }
                }
            }

            if (error) {
                answer.append("error\n");
            } else {
                StringBuilder str = new StringBuilder("[");
                while (!numbers.isEmpty()) {
                    if (head) {
                        str.append(numbers.removeFirst());
                    } else {
                        str.append(numbers.removeLast());
                    }
                    str.append(",");
                }
                if (str.length() > 1) {
                    str.deleteCharAt(str.length() - 1);
                }
                str.append("]");

                answer.append(str).append("\n");
            }
        }

        System.out.println(answer);
    }
}
