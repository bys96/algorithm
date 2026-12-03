import java.util.*;

class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = new int[2];
        for(int i=1; i<=yellow; i++){
            if(yellow%i==0){
                int num = yellow/i;
                if(((i+2)*2 + (num+2)*2 - 4) == brown){
                    answer[0] = num+2;
                    answer[1] = i+2;
                    break;
                }
            }
        }
        
        return answer;
    }
}