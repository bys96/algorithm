import java.util.*;

class Solution {
    public int[] solution(int[] prices) {
        int[] answer = new int[prices.length];
        Stack<Integer> stack = new Stack<>();
        
        for(int i=0; i<prices.length; i++){
            while(true){
                if(i==0 || stack.size()==0) break;
                
                int top = prices[stack.peek()];
                int num = prices[i];
                
                if(num<top){
                    answer[stack.peek()] = i - stack.peek();
                    stack.pop();
                }else{
                    break;
                }
            }
            stack.push(i);
        }
        while(stack.size()>0){
            answer[stack.peek()] = prices.length-1 - stack.pop();
        }
        
        return answer;
    }
}