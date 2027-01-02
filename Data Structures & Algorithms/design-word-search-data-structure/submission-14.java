class WordDictionary {
    private class TrieNode {
        boolean wordEnd;
        // Map<Character, TrieNode> children; // convert to arr
        TrieNode[] children;
        TrieNode() {
            // children = new HashMap<>();
            children = new TrieNode[26];
        }
    }
    private TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode cur = root;
        for (char c : word.toCharArray()) {
            // cur.children.putIfAbsent(c, new TrieNode());
            if (cur.children[c - 'a'] == null) cur.children[c - 'a'] = new TrieNode();
            // cur = cur.children.get(c);
            cur = cur.children[c - 'a'];
        }
        cur.wordEnd = true;
    }
    private boolean dfs(TrieNode cur, int i, String word) {
        // if (cur == null) return false;
        for (int j = i; j < word.length(); j++) {
            char c = word.charAt(j);
            if (c == '.') {
                // for (Map.Entry<Character, TrieNode> e : cur.children.entrySet()) {
                for (TrieNode node : cur.children) {
                    // if (dfs(e.getValue(), j + 1, word)) return true;
                    if (node != null && dfs(node, j + 1, word)) return true;
                }
                return false;
            } else {
                // cur = cur.children.get(c);
                cur = cur.children[c - 'a'];
                if (cur == null) return false;
            }
        }
        return cur.wordEnd;
    }

    public boolean search(String word) {
        return dfs(root, 0, word);
    }
}
// System.out.printf("%s %s %n", word, c);
