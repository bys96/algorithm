import java.util.*;

class Solution {
    public int solution(String dirs) {
        int answer = 0;
        int[] arr = {0,0};
        Set<String> set = new HashSet<>();
        
        for(int i=0; i<dirs.length(); i++){
            char c = dirs.charAt(i);
            if(c=='U' && arr[1] < 5){
                arr[1] += 1;
                set.add(arr[0]+","+(arr[1]-1)+":"+arr[0]+","+arr[1]);
            }else if(c=='D' && arr[1] > -5){
                arr[1] -= 1;
                set.add(arr[0]+","+arr[1]+":"+arr[0]+","+(arr[1]+1));
            }else if(c=='L' && arr[0] > -5){
                arr[0] -= 1;
                set.add(arr[0]+","+arr[1]+":"+(arr[0]+1)+","+arr[1]);
            }else if(c=='R' && arr[0] < 5){
                arr[0] += 1;
                set.add((arr[0]-1)+","+arr[1]+":"+arr[0]+","+arr[1]);
            }
            
            
        }
        answer = set.size();
        System.out.print(set.toString());
        return answer;
    }
}