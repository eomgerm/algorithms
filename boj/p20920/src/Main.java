import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.*;
import java.util.StringTokenizer;

/*
  빠른 입출력 모드로 생성!
  BAEKJOON 20920 영단어 암기는 괴로워
  https://www.acmicpc.net/problem/20920
 */

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        // 코드를 작성하세요.

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        Map<String, Integer> words = new HashMap<>();

        for (int i = 0; i < N; i++) {
            String word = br.readLine();
            if (word.length() < M) continue;
            words.merge(word, 1, Integer::sum);
        }

        List<String> wordList = new ArrayList<>(words.keySet());

        wordList.sort(Comparator.<String>comparingInt(words::get).reversed().thenComparing(Comparator.comparingInt(String::length).reversed()).thenComparing(Comparator.naturalOrder()));

        for (String word : wordList) {
            bw.write(word + "\n");
        }
        bw.flush();
        bw.close();
    }
}
