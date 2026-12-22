import java.util.*;
class Solution {
    public String solution(int[] numbers) {
        String answer = "";
        String s[] = new String[numbers.length];
        for(int i = 0; i < numbers.length; i++){
            s[i] = String.valueOf(numbers[i]);
        }
        
        Arrays.sort(s, (a, b) -> (b+a).compareTo(a+b));
        if(s[0].equals("0")) return "0";
        for(String s1 : s){
            answer+=s1;
        }
        return answer;
    }
}