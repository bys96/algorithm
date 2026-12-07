import java.util.*;

class Solution {
    public String[] solution(int n, int[] arr1, int[] arr2) {
        String[] answer = new String[n];

        String[] str1 = makeArr(arr1, n);
        String[] str2 = makeArr(arr2, n);

        for(int i = 0; i < n; i++) {
            String result = "";

            for(int j = 0; j < n; j++) {
                if(str1[i].charAt(j) == '#' || str2[i].charAt(j) == '#') {
                    result += "#";
                } else {
                    result += " ";
                }
            }

            answer[i] = result;
        }

        return answer;
    }

    public String[] makeArr(int[] arr, int n) {
        String[] str = new String[arr.length];

        for(int i = 0; i < arr.length; i++) {
            String bin = Integer.toBinaryString(arr[i]);
            bin = String.format("%" + n + "s", bin).replace(' ', '0');

            String num = "";

            for(int j = 0; j < bin.length(); j++) {
                if(bin.charAt(j) == '1') {
                    num += "#";
                } else {
                    num += " ";
                }
            }

            str[i] = num;
        }

        return str;
    }
}