class Solution {
    public String solution(int n, int t, int m, int p) {
        String answer = "";
        String str = "";

        int num = 0;

        while(str.length() < t * m){
            str += Integer.toString(num, n).toUpperCase();
            num++;
        }

        for(int i = 0; i < t * m; i++){
            if(i % m == p - 1){
                answer += str.charAt(i);
            }
        }

        return answer;
    }
}