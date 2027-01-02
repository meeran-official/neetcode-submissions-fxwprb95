class Solution {
    int M, N;
    char[][] board;
    StringBuilder sb;
    List<String> res;
    Set<String> visit;
    public List<String> findWords(char[][] board, String[] words) {
        visit = new HashSet<>();
        M = board.length; N = board[0].length;
        sb = new StringBuilder();
        res = new ArrayList<>();
        this.board = board;
        trie(words);
        for (int r = 0; r < M; r++) {
            for (int c = 0; c < N; c++) {
                dfs(r, c, root.children.get(board[r][c]), "");
            }
        }
        return res;
    }
    private void dfs(int r, int c, TrieNode cur, String word) {
        if (cur == null) return;
        visit.add(r + "," + c);
        word += board[r][c];
        if (cur.word) {
            res.add(word);
            cur.word = false;
        }
        // System.out.printf("%s %s %s %n", res, board[r][c], sb.toString());
        for (int[] n : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
            int dr = r + n[0], dc = c + n[1];
            if (Math.min(dr, dc) < 0 || dr == M || dc == N || visit.contains(dr + "," + dc)) continue;
            dfs(dr, dc, cur.children.get(board[dr][dc]), word);
        }
        visit.remove(r + "," + c);
    }
    private class TrieNode {
        boolean word;
        Map<Character, TrieNode> children;
        TrieNode() {
            children = new HashMap<>();
        }
    }
    private TrieNode root;
    private void trie(String[] words) {
        root = new TrieNode();
        for (String word : words) {
            TrieNode cur = root;
            for (char c : word.toCharArray()) {
                cur.children.putIfAbsent(c, new TrieNode());
                cur = cur.children.get(c);
            }
            cur.word = true;
        }
    }

}
