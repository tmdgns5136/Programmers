import java.util.*;
class Solution {
    public String[] solution(String[] record) {
        String[] answer = {};
        HashMap<String, String>map = new HashMap<>();
        ArrayList<String> list = new ArrayList<>();
        for(String r : record){
            String s[] = r.split(" ");
            if(s[0].equals("Enter") || s[0].equals("Change")){
                map.put(s[1], s[2]);
            }
        }
        for(String r : record){
            String s[] = r.split(" ");
            if(s[0].equals("Enter")){
                list.add(map.get(s[1]) + "님이 들어왔습니다.");
            }
            else if(s[0].equals("Leave")){
                list.add(map.get(s[1]) + "님이 나갔습니다.");
            }
        }
        return list.toArray(new String[0]);
    }
}