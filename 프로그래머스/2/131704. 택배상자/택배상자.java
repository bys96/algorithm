import java.util.*;

class Solution {
    public int solution(int[] order) {
        int answer = 0;
        Stack<Integer> stack = new Stack<>();
        int box = 1;

        for(int i = 0; i < order.length; i++) {
            while(box <= order.length && box <= order[i]) {
                stack.push(box);
                box++;
            }

            if(!stack.isEmpty() && stack.peek() == order[i]) {
                stack.pop();
                answer++;
            } else {
                break;
            }
        }

        return answer;
    }
}
