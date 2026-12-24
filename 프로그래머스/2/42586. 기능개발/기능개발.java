//11:02

//93 -> 7
//30 -> 3
//55 -> 11

//list[0,0,0]
//count = 0

//for speeds에 맞게 각각 더하기
    //if 값이 100이상이 되면 값 0으로 만들기.
        //list내 100이상인 애들 수 세기. 
        //answer에 기입
        //검색대상에서 제외.
    //중지 시점 : 1이 더이상 없을 때.

import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        int[] answer = {};
        
        List<Integer> days = new ArrayList<>();
        List<Integer> answers = new ArrayList<>();
        int start=0;
        int count=1;
        int end = progresses.length;
        boolean finish = false;
        
        while(!finish){
            progresses[start] =progresses[start] + speeds[start];
            if(progresses[start]>=100) {
                days.add(count);
                count = 0;
                start += 1;
            }
            if(start>=end) {break;}
            count++;
        }
        
        int old = days.get(0);
        count = 1;
        for(int i=1; i<days.size(); i++){
            int cur = days.get(i);
            if(cur <= old) {count++;}
            else{
                answers.add(count);
                old = cur;
                count = 1;
            }
        }
        
        answers.add(count);
        

        return answers.stream().mapToInt(i->i).toArray();
    }
}