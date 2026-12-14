class Solution {
    char arr[] = {'A', 'E', 'I', 'O', 'U'};
    int answer = 0;
    int sum = 0;
    public int solution(String word) {
        dfs(word, 0, "");
        return answer;
    }
    private void dfs(String word, int depth, String s){
        if(word.equals(s)){
            answer = sum;
            return;
        }
        if(depth == 5){
            return;
        }
        for(int i = 0; i < 5; i++){
            sum++;
            dfs(word, depth + 1, s + arr[i]);
        }
    }
}