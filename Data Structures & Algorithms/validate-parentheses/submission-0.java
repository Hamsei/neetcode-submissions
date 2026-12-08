class Solution {
    public boolean isValid(String s) {
 Stack<Character> stack = new Stack<>();
        Map<Character, Character> map = new HashMap<>();
        map.put('(', ')');
        map.put('{', '}');
        map.put('[', ']');

        for (char bracket : s.toCharArray()) {
            if (map.containsKey(bracket)) {
                stack.push(bracket);
            } else {
                if (stack.isEmpty()) return false; // no matching opening
                char open = stack.pop();
                if (map.get(open) != bracket) return false; // mismatch
            }
        }

        // If stack is empty, all brackets matched
        return stack.isEmpty();


    }
}
