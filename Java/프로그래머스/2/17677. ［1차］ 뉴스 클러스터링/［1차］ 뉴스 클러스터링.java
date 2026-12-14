// J(A, B) = 교집합 / 합집합
import java.util.*;
class Solution {
    public int solution(String str1, String str2) {
        int answer = 0;
        int gyo = 0;
        str1 = str1.toUpperCase();
        str2 = str2.toUpperCase();
        // str1 2글자씩
        List<String> list1 = new LinkedList<>();
        // str2 2글자씩
        List<String> list2 = new LinkedList<>();
        for(int i = 0; i < str1.length() - 1; i++){
            String s = str1.substring(i, i+2);
            if(s.matches("^[A-Z]+$")){
                list1.add(s);
            }
        }
        for(int i = 0; i < str2.length() - 1; i++){
            String s = str2.substring(i, i+2);
            if(s.matches("^[A-Z]+$")){
                list2.add(s);
            }
        }
        if(list1.isEmpty() && list2.isEmpty()){
            return 65536;
        }
        for(String s : list1){
            if(list2.contains(s)){
                list2.remove(s);
                gyo++;
            }
        }
        return (int)((double)gyo / (list1.size() + list2.size()) * 65536);
    }
}