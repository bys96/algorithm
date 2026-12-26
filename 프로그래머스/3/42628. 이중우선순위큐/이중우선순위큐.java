import java.util.*;

class Solution {
    public int[] solution(String[] operations) {
        int[] answer = {};
        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < operations.length; i++){
            String[] str = operations[i].split(" ");
            int num = Integer.parseInt(str[1]);

            if(str[0].equals("I")){
                list.add(num);
                Collections.sort(list);
            }else if(!list.isEmpty()){
                if(num == 1){
                    list.remove(list.size() - 1);
                }else{
                    list.remove(0);
                }
            }
        }

        if(list.isEmpty()){
            answer = new int[]{0, 0};
        }else{
            answer = new int[]{
                list.get(list.size() - 1),
                list.get(0)
            };
        }

        return answer;
    }
}