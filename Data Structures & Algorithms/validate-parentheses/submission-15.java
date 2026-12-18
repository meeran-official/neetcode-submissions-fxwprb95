class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> pair = Map.of(
            '}', '{',
            ']', '[',
            ')', '('
        );
        Set<Character> open = Set.of('{', '[', '(');
        Stack<Character> stack = new Stack<>();
        for(char c : s.toCharArray()) {
            if(open.contains(c)) {
                stack.push(c);
            } else {
                if(stack.isEmpty() || pair.get(c) != stack.pop()) return false;
            }
        }
        return stack.isEmpty();
    }
}
