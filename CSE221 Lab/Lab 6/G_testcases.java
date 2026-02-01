import java.io.*;
import java.util.*;

public class G_testcases {

    public static void main(String args[]) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tests = Integer.parseInt(br.readLine());

        while (tests-- > 0) {
            int N = Integer.parseInt(br.readLine());
            String[] wordlist = new String[N];
            for (int i = 0; i < N; i++) {
                wordlist[i] = br.readLine();
            }

            ArrayList<Integer>[] adj = new ArrayList[26];
            for (int i = 0; i < 26; i++) adj[i] = new ArrayList<>();

            int[] indegree = new int[26];
            Arrays.fill(indegree, -1);

            // mark present characters
            for (String w : wordlist) {
                for (char c : w.toCharArray()) {
                    indegree[c - 'a'] = 0;
                }
            }

            boolean invalid = false;

            // build graph
            for (int i = 0; i < N - 1; i++) {
                String word1 = wordlist[i];
                String word2 = wordlist[i + 1];

                if (word1.length() > word2.length() && word1.startsWith(word2)) {
                    System.out.println(-1);
                    invalid = true;
                    break;
                }

                int len = Math.min(word1.length(), word2.length());
                for (int j = 0; j < len; j++) {
                    char c1 = word1.charAt(j);
                    char c2 = word2.charAt(j);

                    if (c1 != c2) {
                        if (!adj[c1 - 'a'].contains(c2 - 'a')) {
                            adj[c1 - 'a'].add(c2 - 'a');
                            indegree[c2 - 'a']++;
                        }
                        break;
                    }
                }
            }

            if (invalid) continue;

            PriorityQueue<Integer> pq = new PriorityQueue<>();
            for (int i = 0; i < 26; i++) {
                if (indegree[i] == 0) pq.add(i);
            }

            StringBuilder sb = new StringBuilder();

            while (!pq.isEmpty()) {
                int u = pq.poll();
                sb.append((char) (u + 'a'));

                for (int v : adj[u]) {
                    indegree[v]--;
                    if (indegree[v] == 0) pq.add(v);
                }
            }

            for (int i = 0; i < 26; i++) {
                if (indegree[i] > 0) {
                    System.out.println(-1);
                    invalid = true;
                    break;
                }
            }

            if (!invalid) System.out.println(sb.toString());
        }
    }
}
