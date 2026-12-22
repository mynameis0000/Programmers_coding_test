//20:21

//(나오면 
//)나오면 이전 거랑 같이 삭제.

import java.util.*;

class Solution {
    boolean solution(String s) {
        if(s.length()%2!=0 || s.charAt(0)==')') return false;
        
        int count = 0;
        for(char c : s.toCharArray()){
            if(count<0) return false;
            
            if(c=='(') count++;
            else count--;
        }
        return count==0 ? true:false;
    }
}