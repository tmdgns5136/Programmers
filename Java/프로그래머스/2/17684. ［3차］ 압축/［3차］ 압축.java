import java.util.*;
class Solution {
    public int[] solution(String msg) {
        int[] answer = {};
        StringBuilder sb = new StringBuilder();
        HashMap<String, Integer>map = new HashMap<>();
        for(int i = 0; i < 26; i++){
            map.put(String.valueOf((char)('A'+i)), i+1);
        }
        int k = 27;
        int i = 0;
        while(i < msg.length()){
            int j = 1;
            while(i + j <= msg.length() && map.containsKey(msg.substring(i, i+j))){
                j++;
            }
            sb.append(map.get(msg.substring(i, i+j-1))).append(" ");
            if(i + j <= msg.length()){
                map.put(msg.substring(i, i+j), k++);
            }
            i = i+j-1;
        }
        answer = new int[map.size() - 26 + 1];
        String[] words = sb.toString().split(" ");
        for(int idx = 0; idx < words.length; idx++){
            answer[idx] = Integer.parseInt(words[idx]);
        }
        return answer;
    }
}