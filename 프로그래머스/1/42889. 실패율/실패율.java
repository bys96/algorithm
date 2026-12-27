import java.util.*;

class Solution {
    public int[] solution(int N, int[] stages) {
        int[] answer = new int[N];
        ArrayList<double[]> list = new ArrayList<>();

        int total = stages.length;

        for(int i = 1; i <= N; i++){
            int count = 0;

            for(int j = 0; j < stages.length; j++){
                if(stages[j] == i){
                    count++;
                }
            }

            double failure = 0;

            if(total != 0){
                failure = (double) count / total;
            }

            list.add(new double[]{i, failure});
            total -= count;
        }

        list.sort((a, b) -> Double.compare(b[1], a[1]));

        for(int i = 0; i < N; i++){
            answer[i] = (int) list.get(i)[0];
        }

        return answer;
    }
}