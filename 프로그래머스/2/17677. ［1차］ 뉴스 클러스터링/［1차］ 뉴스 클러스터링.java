
import java.util.*;

class Solution {
    public int solution(String str1, String str2) {
        int answer = 0;
        String Str1 = str1.toUpperCase();
        String Str2 = str2.toUpperCase();

        List<String> arr1 = new ArrayList<>();
        List<String> arr2 = new ArrayList<>();

        for(int i = 0; i < Str1.length() - 1; i++) {
            char c1 = Str1.charAt(i);
            char c2 = Str1.charAt(i + 1);

            if(c1 >= 65 && c1 <= 90 && c2 >= 65 && c2 <= 90) {
                arr1.add(Str1.substring(i, i + 2));
            }
        }

        for(int i = 0; i < Str2.length() - 1; i++) {
            char c1 = Str2.charAt(i);
            char c2 = Str2.charAt(i + 1);

            if(c1 >= 65 && c1 <= 90 && c2 >= 65 && c2 <= 90) {
                arr2.add(Str2.substring(i, i + 2));
            }
        }

        int intersection = 0;

        for(String s : arr1) {
            if(arr2.contains(s)) {
                intersection++;
                arr2.remove(s);
            }
        }

        int union = arr1.size() + arr2.size();

        if(union == 0) {
            answer = 65536;
        } else {
            answer = (int)((double)intersection / union * 65536);
        }

        return answer;
    }
}
