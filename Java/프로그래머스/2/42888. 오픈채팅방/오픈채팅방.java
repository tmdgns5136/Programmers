import java.util.*;
class Solution {
    public String[] solution(String[] record) {
        String[] answer = {};
        HashMap<String, String>map = new HashMap<>();
        ArrayList<String> list = new ArrayList<>();
        for(String r : record){
            String s[] = r.split(" ");
            if(s[0].equals("Enter")){
                map.put(s[1], s[2]);
                list.add(s[0] + " " + s[1]);
            }
            else if(s[0].equals("Leave")){
                list.add(s[0] + " " + s[1]);
            }
            else if(s[0].equals("Change")){
                map.put(s[1], s[2]);
            }
        }
        answer = new String[list.size()];
        for(int i = 0; i < list.size(); i++){
            String s[] = list.get(i).split(" ");
            if(s[0].equals("Enter")){
                answer[i] = map.get(s[1]) + "님이 들어왔습니다.";
            }
            else if(s[0].equals("Leave")){
                answer[i] = map.get(s[1]) + "님이 나갔습니다.";
            }
        }
        return answer;
    }
}