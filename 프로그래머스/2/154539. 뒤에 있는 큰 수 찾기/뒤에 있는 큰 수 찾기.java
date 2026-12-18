import java.util.*;

class Solution {
    public int[] solution(int[] numbers) {
        int[] answer = new int[numbers.length];
        List<Integer> list = new ArrayList<>();

        Arrays.fill(answer, -1);

        for(int i = 0; i < numbers.length; i++) {

            while(!list.isEmpty() && numbers[list.get(list.size()-1)] < numbers[i]) {
                answer[list.remove(list.size()-1)] = numbers[i];
            }

            list.add(i);
        }

        return answer;
    }
}