//다시 풀어볼 문제.


import java.util.*;

class Solution {
    public String[] solution(String[] files) {
        List<String[]> list = new ArrayList();
        
        //나누기 - substring()
        for(String str : files){
            list.add(divied(str));
        }
        
        //정렬 - compareTo(객체), Integer.compare(기본형 숫자)
        list.sort((a,b) -> {
            int headCompare = a[0].toLowerCase().compareTo(b[0].toLowerCase());
            if(headCompare!=0)
                return headCompare;
            int numA = Integer.parseInt(a[1]);
            int numB = Integer.parseInt(b[1]);
            if(numA!=numB)
                return Integer.compare(numA, numB);
            return 0;
        });
        
        String[] answer = new String[list.size()];
        for(int i=0; i<list.size(); i++){
            String[] parts = list.get(i);
            answer[i] = parts[0] + parts[1] + parts[2];
        }
        
        return answer;
    }
    
    public String[] divied(String str){
        int len = str.length();
        int startIdx = 0;
        while(startIdx<len && !Character.isDigit(str.charAt(startIdx))){
            startIdx++;
        }
        int endIdx = startIdx;
        while(endIdx<len && Character.isDigit(str.charAt(endIdx)) && (endIdx-startIdx) <= 5){
            endIdx++;
        }
        
        String head = str.substring(0, startIdx);
        String number = str.substring(startIdx, endIdx);
        String tail = str.substring(endIdx);
        
        return new String[]{head, number, tail};
    }
    
}