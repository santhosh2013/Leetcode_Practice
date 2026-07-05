package Tries;

import java.util.*;

public class ImplementTrie {

    public static void main(String[] args) {
        Trie trie = new Trie();

        trie.insert("apple");
        System.out.println("search(apple):   " + trie.search("apple"));
        System.out.println("search(app):     " + trie.search("app"));
        System.out.println("startsWith(app): " + trie.startsWith("app"));

        trie.insert("app");
        System.out.println("search(app):     " + trie.search("app"));

        trie.insert("apply");
        System.out.println("startsWith(appl):" + trie.startsWith("appl"));
        System.out.println("search(apples):  " + trie.search("apples"));
    }

    static class Trie {

        private TrieNode root;

        private static class TrieNode {
            Map<Character, TrieNode> children = new HashMap<>();
            boolean isEnd = false;
        }

        public Trie() {
            root = new TrieNode();
        }

        public void insert(String word) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                curr.children.putIfAbsent(c, new TrieNode());
                curr = curr.children.get(c);
            }
            curr.isEnd = true;
        }

        public boolean search(String word) {
            TrieNode node = traverse(word);
            return node != null && node.isEnd;
        }

        public boolean startsWith(String prefix) {
            return traverse(prefix) != null;
        }

        private TrieNode traverse(String s) {
            TrieNode curr = root;
            for (char c : s.toCharArray()) {
                if (!curr.children.containsKey(c)) {
                    return null;
                }
                curr = curr.children.get(c);
            }
            return curr;
        }
    }
}

   //208
  //T.C:O(L)
 //S.C:O(total chars)
//Children Map + isEnd Flag approach