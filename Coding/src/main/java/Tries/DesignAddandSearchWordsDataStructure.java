package Tries;

import java.util.*;

public class DesignAddandSearchWordsDataStructure {

    public static void main(String[] args) {
        WordDictionary wd = new WordDictionary();

        wd.addWord("bad");
        wd.addWord("dad");
        wd.addWord("mad");

        System.out.println("search(pad): " + wd.search("pad"));
        System.out.println("search(bad): " + wd.search("bad"));
        System.out.println("search(.ad): " + wd.search(".ad"));
        System.out.println("search(b..): " + wd.search("b.."));
        System.out.println("search(..d): " + wd.search("..d"));
        System.out.println("search(...): " + wd.search("..."));
        System.out.println("search(....):" + wd.search("...."));
    }

    static class WordDictionary {

        private static class TrieNode {
            Map<Character, TrieNode> children = new HashMap<>();
            boolean isEnd = false;
        }

        private TrieNode root;

        public WordDictionary() {
            root = new TrieNode();
        }

        public void addWord(String word) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                curr.children.putIfAbsent(c, new TrieNode());
                curr = curr.children.get(c);
            }
            curr.isEnd = true;
        }

        public boolean search(String word) {
            return dfs(word, 0, root);
        }

        private boolean dfs(String word, int index, TrieNode node) {
            if (index == word.length()) {
                return node.isEnd;
            }

            char c = word.charAt(index);

            if (c == '.') {
                for (TrieNode child : node.children.values()) {
                    if (dfs(word, index + 1, child)) {
                        return true;
                    }
                }
                return false;
            } else {
                TrieNode child = node.children.get(c);
                if (child == null) return false;
                return dfs(word, index + 1, child);
            }
        }
    }
}

   //211
  //T.C:O(L) add; O(L) to O(26^L) search
 //S.C:O(total characters)
//Trie + DFS for Wildcard approach