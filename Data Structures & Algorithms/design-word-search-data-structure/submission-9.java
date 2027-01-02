class WordDictionary {
    private class TrieNode {
        boolean wordEnd;
        Map<Character, TrieNode> children; // convert to arr
        TrieNode() {children = new HashMap<>();}
    }
    private TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode cur = root;
        for (char c : word.toCharArray()) {
            cur.children.putIfAbsent(c, new TrieNode());
            cur = cur.children.get(c);
        }
        cur.wordEnd = true;
    }
    private boolean dfs(TrieNode cur, int i, String word) {
        if (i == word.length()) return false;
        for (int j = i; j < word.length(); j++) {
            char c = word.charAt(j);
            // System.out.printf("%s %s %n", word, c);
            if (c == '.') {
                for (Map.Entry<Character, TrieNode> e : cur.children.entrySet()) {
                    if (j + 1 < word.length()) {
                        if (dfs(e.getValue(), j + 1, word)) return true;
                    } else if (e.getValue().wordEnd) {
                        return true;
                    }
                }
                return false;
            } else {
                cur = cur.children.get(c);
                if (cur == null) return false;
            }
        }
        return cur.wordEnd;
    }

    public boolean search(String word) {
        TrieNode cur = root;
        return dfs(cur, 0, word);
    }
}
