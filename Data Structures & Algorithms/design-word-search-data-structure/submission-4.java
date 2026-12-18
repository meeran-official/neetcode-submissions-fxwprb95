class WordDictionary {
    private class TrieNode {
        boolean wordEnd;
        Map<Character, TrieNode> children = new HashMap<>();
    }
    private TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode cur = root;
        for(char c : word.toCharArray()) {
            cur.children.putIfAbsent(c, new TrieNode());
            cur = cur.children.get(c);
        }
        cur.wordEnd = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }
    private boolean dfs(String word, int j, TrieNode cur) {
        if(j == word.length()) return false;
        for(int i = j; i < word.length(); i++) {
            char c = word.charAt(i);
            if(c == '.') {
                for(Map.Entry<Character, TrieNode> entry : cur.children.entrySet()) {
                    if(dfs(word, i + 1, entry.getValue())) {
                        return true;
                    }
                    return false;
                }
            } else {
                if(!cur.children.containsKey(c)) return false;
                cur = cur.children.get(c);
            }
        }
        return cur.wordEnd;
    }
}
