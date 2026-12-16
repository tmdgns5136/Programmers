import java.util.*;
class Solution {
    public int[] solution(int[] prices) {
        int[] answer = new int[prices.length];
        Queue<Integer>queue = new LinkedList<>();
        for(int price : prices){
            queue.add(price);
        }
        for(int i = 0; i < prices.length; i++){
            int n = queue.poll();
            for(int a : queue){
                answer[i]++;
                if(n > a){
                    break;
                }
            }
        }
        return answer;
    }
}