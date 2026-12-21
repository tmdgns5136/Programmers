class Solution {
    public int solution(String skill, String[] skill_trees) {
        int answer = 0;
        for(String s1 : skill_trees){
            String s2 = s1.replaceAll("[^" + skill + "]", "");
            if(skill.startsWith(s2)) answer++;
        }
        return answer;
    }
}