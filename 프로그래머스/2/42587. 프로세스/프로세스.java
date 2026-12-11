import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        Queue<int[]> queue = new LinkedList<>();

        for (int i = 0; i < priorities.length; i++) {
            queue.offer(new int[]{priorities[i], i});
        }

        int answer = 0;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            boolean flag = false;

            for (int[] p : queue) {
                if (p[0] > current[0]) {
                    flag = true;
                    break;
                }
            }

            if (flag) {
                queue.offer(current);
            } else {
                answer++;

                if (current[1] == location) {
                    return answer;
                }
            }
        }

        return answer;
    }
}