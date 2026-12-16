import java.util.*;
class Solution {
    public int solution(int[] order) {
        int answer = 0;
        Stack<Integer>stack = new Stack<>();
        int x = 1;
        stack.push(x++);
        int i = 0;
        while(true){
            if(stack.isEmpty() || order[i] != stack.peek()){
                if(x <= order.length){
                    stack.push(x++);
                }
                else{
                    break;
                }
            }
            else if(order[i] == stack.peek()){
                answer++;
                stack.pop();
                i++;
            }
        }
        return answer;
    }
}