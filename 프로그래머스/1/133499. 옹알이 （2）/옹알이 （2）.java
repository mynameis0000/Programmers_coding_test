import java.util.*;
    
class Solution {
    public int solution(String[] babbling) {
        int answer = 0;
        String[] words = {"aya", "ye", "woo", "ma"};
        
        //ayaaya
        for(String str : babbling){
            int idx = 0;         
            String prev = "";    
            boolean isValid = true;
            
            while (idx < str.length()) {
                boolean matched = false;
                for (String w : words) {
                    if (!w.equals(prev) && str.startsWith(w, idx)) {
                        idx += w.length();  
                        prev = w;           
                        matched = true;
                        break;
                    }
                }
                if (!matched) {
                    isValid = false;
                    break; 
                }
            }
            
            if (isValid) {
                answer++;
            }
        }
        return answer;
    }
}