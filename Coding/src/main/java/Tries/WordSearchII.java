package Tries;

import java.util.*;

public class WordSearchII {

    public static void main(String[] args) {
        char[][] board = {
                {'o','a','a','n'},
                {'e','t','a','e'},
                {'i','h','k','r'},
                {'i','f','l','v'}
        };
        String[] words = {"oath", "pea", "eat", "rain"};

        Solution sol = new Solution();
        List<String> found = sol.findWords(board, words);
        System.out.println("Found words: " + found);
    }

    static class Solution {

        private static class TrieNode {
            Map<Character, TrieNode> children = new HashMap<>();
            String word = null;
        }

        public List<String> findWords(char[][] board, String[] words) {
            List<String> result = new ArrayList<>();
            TrieNode root = buildTrie(words);

            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[0].length; c++) {
                    dfs(board, r, c, root, result);
                }
            }
            return result;
        }

        private TrieNode buildTrie(String[] words) {
            TrieNode root = new TrieNode();
            for (String word : words) {
                TrieNode curr = root;
                for (char ch : word.toCharArray()) {
                    curr.children.putIfAbsent(ch, new TrieNode());
                    curr = curr.children.get(ch);
                }
                curr.word = word;
            }
            return root;
        }

        private void dfs(char[][] board, int r, int c, TrieNode node, List<String> result) {
            if (r < 0 || r >= board.length || c < 0 || c >= board[0].length) return;

            char ch = board[r][c];
            if (ch == '#' || !node.children.containsKey(ch)) return;

            node = node.children.get(ch);

            if (node.word != null) {
                result.add(node.word);
                node.word = null;
            }

            board[r][c] = '#';
            dfs(board, r + 1, c, node, result);
            dfs(board, r - 1, c, node, result);
            dfs(board, r, c + 1, node, result);
            dfs(board, r, c - 1, node, result);
            board[r][c] = ch;
        }
    }
}

   //212
  //T.C:O(M·N·4·3^(L-1))
 //S.C:O(total chars)
//Trie + DFS Backtracking approach