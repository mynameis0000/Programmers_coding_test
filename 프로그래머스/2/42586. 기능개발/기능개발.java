import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        int[] answer = {};
        int temp = 0;
        int day = 0;
        List<Integer> days = new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        
        for(int i=0; i<progresses.length; i++){
            temp = 100-progresses[i];
            if(temp==0 || temp<speeds[i]){
                days.add(1);
                continue;
            }
            else{day = temp/speeds[i];} 
            if(temp%speeds[i]>0) day++;   
            days.add(day);
        }
        
        int old = days.get(0);
        int count = 1;
        for(int i=1; i<progresses.length; i++){
            int cur = days.get(i);
            if(cur<=old) count++;
            else{
                result.add(count);
                old = cur;
                count = 1;
            }
        }
        result.add(count);
        return result.stream().mapToInt(i->i).toArray();
    }
}