import java.util.*;
class Solution {
    public String[] solution(String[] files) {
        String[] answer = files.clone();
        Arrays.sort(answer, (s1, s2) -> {
            String f1[] = splitFile(s1);
            String f2[] = splitFile(s2);
            // IgnoreCase -> 대소문자를 무시한다.
            int n = f1[0].compareToIgnoreCase(f2[0]);
            if(n != 0){
                return n;
            }
            int num1 = Integer.parseInt(f1[1]);
            int num2 = Integer.parseInt(f2[1]);
            
            return num1 - num2;
        });
        
        return answer;
    }
    private String[] splitFile(String s){
        int first = -1;
        int last = -1;
        boolean check = false;
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            // 숫자면
            if(Character.isDigit(c)){
                if(!check){
                    first = i;
                    check = true;
                }
                last = i;
                if(i - first == 4) break;
            }
            else if(check) break;
        }
        String head = s.substring(0, first);
        String num = s.substring(first, last+1);
        return new String[] {head, num};
    }
}