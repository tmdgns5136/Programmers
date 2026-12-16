class Solution {
    public int solution(int n, int k) {
        int answer = 0;
        String s = Integer.toString(n, k);
        int i = 0;
        String []sNot0 = s.split("0");
        for(String s1 : sNot0){
            if(s1.isEmpty() || s1.equals("1")){
                continue;
            }
            if(check(s1)){
                answer++;
            }
        }
        return answer;
    }
    private boolean check(String s){
        long n = Long.parseLong(s);
        for(int i = 2; i <= (int)Math.sqrt(n); i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
}