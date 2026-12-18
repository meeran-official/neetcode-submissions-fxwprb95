class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> pair = Map.of(
            '}', '{',
            ']', '[',
            ')', '('
        );
        Stack<Character> stack = new Stack<>();
        for(char c : s.toCharArray()) {
            if(pair.containsKey(c)) {
                if(stack.isEmpty() || pair.get(c) != stack.pop()) return false;
            } else {
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }
}
