import java.util.*;

class Solution {
    public int solution(int[] wallet, int[] bill) {
        int answer = 0;
        while(true){
            int max = Math.max(bill[0],bill[1]);
            int min = Math.min(bill[0],bill[1]);
            int wmax = Math.max(wallet[0],wallet[1]);
            int wmin = Math.min(wallet[0],wallet[1]);
            if(max <= wmax && min <= wmin){
                return answer;
            }else{
                bill[0] = max/2;
                bill[1] = min;
                answer++;
            }   
        }
    }
}