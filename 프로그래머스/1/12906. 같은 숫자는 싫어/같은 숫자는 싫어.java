//20:08

import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        int[] answer = {};
        List<Integer> list = new ArrayList(); 
        int per = 0;
        int old = -1;
        for(int i: arr){
            per = i;
            if(per==old) continue;
            list.add(per);
            old = per;
        }

        
        return list.stream().mapToInt(i->i).toArray();
    }
}