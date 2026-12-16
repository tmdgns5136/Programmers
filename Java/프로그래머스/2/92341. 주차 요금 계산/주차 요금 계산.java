import java.util.*;
class Solution {
    public int[] solution(int[] fees, String[] records) {
        int[] answer = {};
        HashMap<String, Integer>fee = new HashMap<>();
        HashMap<String, Integer>map = new HashMap<>();
        for(String record : records){
            String s[] = record.split(" ");
            if(s[2].equals("IN")){
                int time = Integer.parseInt(s[0].substring(0,2))*60 + Integer.parseInt(s[0].substring(3,5));
                map.put(s[1], time);
            }
            else if(s[2].equals("OUT")){
                int time = Integer.parseInt(s[0].substring(0,2))*60 + Integer.parseInt(s[0].substring(3,5));
                fee.put(s[1], fee.getOrDefault(s[1], 0) + time - map.get(s[1]));
                map.put(s[1], -1);
            }
        }
        answer = new int[map.size()];
        List<String> keyList = new ArrayList<>(map.keySet());
        Collections.sort(keyList);
        int i = 0;
        for(String key : keyList){
            int time = fee.getOrDefault(key, 0);
            if(map.get(key) != -1){
                time += (23 * 60 + 59) - map.get(key);
            }
            answer[i++] = fees[1] + (fees[0] < time ? (time - fees[0] + fees[2] - 1)
/fees[2]*fees[3] : 0);
        }
        return answer;
    }
}