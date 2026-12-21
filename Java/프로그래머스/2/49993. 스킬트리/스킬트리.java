class Solution {
    public int solution(String skill, String[] skill_trees) {
        int answer = 0;
        boolean check = false;
        for(String s : skill_trees){
            check = true;
            int i = 0;
            for(int j = 0; j < s.length(); j++){
                char cur = s.charAt(j);
                int pos = skill.indexOf(cur);
                if(pos != -1){
                    if(pos == i) i++;
                    else{
                        check = false;
                        break;
                    }
                }
            }
            if(check) answer++;
        }
        return answer;
    }
}