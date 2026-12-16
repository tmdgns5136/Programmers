class Solution {
    public String solution(int n, int t, int m, int p) {
        String answer = "";
        int i = 0;
        int x = 1;
        while(answer.length() < t){
            String s = Integer.toString(i, n);
            for(int j = 0; j < s.length(); j++){
                if(p == x && answer.length() < t){
                    answer += s.substring(j, j+1).toUpperCase();
                }
                x = x+1 > m ? 1 : x+1;
                
            }
            i++;
        }
        return answer;
    }
}