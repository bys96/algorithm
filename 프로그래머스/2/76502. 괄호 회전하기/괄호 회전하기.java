import java.util.*;

class Solution {
    public int solution(String s) {
        int answer = 0;

        for (int i = 0; i < s.length(); i++) {
            String str = s.substring(i) + s.substring(0, i);
            Stack<Character> stack = new Stack<>();
            boolean valid = true;

            for (char c : str.toCharArray()) {
                if (c == '(' || c == '[' || c == '{') {
                    stack.push(c);
                } else {
                    if (stack.isEmpty()) {
                        valid = false;
                        break;
                    }

                    char top = stack.pop();

                    if ((c == ')' && top != '(') ||
                        (c == ']' && top != '[') ||
                        (c == '}' && top != '{')) {
                        valid = false;
                        break;
                    }
                }
            }

            if (valid && stack.isEmpty()) {
                answer++;
            }
        }

        return answer;
    }
}