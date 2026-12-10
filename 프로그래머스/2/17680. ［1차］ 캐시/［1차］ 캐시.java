import java.util.*;

class Solution {
    public int solution(int cacheSize, String[] cities) {
        int answer = 0;

        if(cacheSize == 0) return cities.length * 5;

        String[] arr = new String[cacheSize];
        Arrays.fill(arr, "");

        for(int i = 0; i < cities.length; i++){
            String city = cities[i].toLowerCase();
            int idx = -1;

            for(int j = 0; j < arr.length; j++){
                if(arr[j].equals(city)){
                    idx = j;
                    break;
                }
            }

            if(idx == -1){
                answer += 5;
            }else{
                answer += 1;
            }

            if(idx != -1){
                for(int j = idx; j < arr.length - 1; j++){
                    arr[j] = arr[j + 1];
                }
            }else{
                for(int j = 0; j < arr.length - 1; j++){
                    arr[j] = arr[j + 1];
                }
            }

            arr[arr.length - 1] = city;
        }

        return answer;
    }
}