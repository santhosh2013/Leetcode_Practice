package Graphs;

import java.util.*;

public class WorldLadder {

    public static void main(String[] args) {
        List<String> list1 = Arrays.asList("hot","dot","dog","lot","log","cog");
        System.out.println("Test 1: " +
                ladderLength("hit", "cog", list1));

        List<String> list2 = Arrays.asList("hot","dot","dog","lot","log");
        System.out.println("Test 2: " +
                ladderLength("hit", "cog", list2));
    }

    public static int ladderLength(String beginWord, String endWord,
                                   List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) return 0;

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        Set<String> visited = new HashSet<>();
        visited.add(beginWord);
        int level = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                if (word.equals(endWord)) {
                    return level;
                }

                char[] chars = word.toCharArray();
                for (int j = 0; j < chars.length; j++) {
                    char original = chars[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[j] = c;
                        String next = new String(chars);
                        if (wordSet.contains(next) && !visited.contains(next)) {
                            visited.add(next);
                            queue.offer(next);
                        }
                    }
                    chars[j] = original;
                }
            }
            level++;
        }

        return 0;
    }
}

   //127
  //T.C:O(n·L²)
 //S.C:O(n·L)
//BFS Shortest Path approach