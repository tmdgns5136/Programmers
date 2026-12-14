import java.util.*;
class Solution {
    public int solution(String dirs) {
        int answer = 0;
        HashSet<String>set = new HashSet<>();
        int x = 0;
        int y = 0;
        for(int i = 0; i < dirs.length(); i++){
            char dir = dirs.charAt(i);
            int nx = x;
            int ny = y;
            if(dir == 'U'){
                ny += 1;
            }
            else if(dir == 'L'){
                nx -= 1;
            }
            else if(dir == 'R'){
                nx += 1;
            }
            else if(dir == 'D'){
                ny -= 1;
            }
            if(nx < -5 || nx > 5 || ny < -5 || ny > 5){
                continue;
            }
            String path1 = x + "," + y + "," + nx + "," + ny;
            String path2 = nx + "," + ny + "," + x + "," + y;
            set.add(path1);
            set.add(path2);
            x = nx;
            y = ny;
        }
        return set.size()/2;
    }
}