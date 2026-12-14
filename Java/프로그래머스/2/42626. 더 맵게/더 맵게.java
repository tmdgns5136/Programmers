import java.util.*;
class Solution {
    public int solution(int[] scoville, int K) {
        int answer = 0;
        PriorityQueue<Integer>queue = new PriorityQueue<>((a,b) -> a.compareTo(b));
        for(int s : scoville){
            queue.add(s);
        }
        while(queue.size() != 1 && queue.peek() < K){
            int first = queue.poll();
            int second = queue.poll();
            queue.add(first + (second * 2));
            answer++;
        }
        if(queue.size() == 1 && queue.poll() < K){
            return -1;
        }
        return answer;
    }
}