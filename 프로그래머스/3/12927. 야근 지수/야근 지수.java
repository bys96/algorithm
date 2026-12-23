import java.util.*;

class Solution {
    public long solution(int n, int[] works) {
        long answer = 0;
        List<Integer> list = new ArrayList<>();

        for (int work : works) {
            list.add(work);
        }

        Collections.sort(list, Collections.reverseOrder());

        while (n > 0 && list.get(0) > 0) {
            int max = list.get(0);

            for (int i = 0; i < list.size(); i++) {
                if (list.get(i) == max) {
                    list.set(i, list.get(i) - 1);
                    n--;
                } else {
                    break;
                }

                if (n == 0) break;
            }

            Collections.sort(list, Collections.reverseOrder());
        }

        for (int work : list) {
            answer += (long) work * work;
        }

        return answer;
    }
}