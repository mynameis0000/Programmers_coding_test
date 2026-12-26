//09:38

//Stack
//while(Stack<=1일 때까지)
    //만일 스택이 엠티, peek()가 현재값과 동일하면, 저장하지 말고, 또한 pop()해버리기.
    //아니라면 저장.
//스택길이==0 ? 1:0

import java.util.*;
class Solution
{
    public int solution(String s)
    {
        Stack<Character> stack = new Stack<>();
        for(char c : s.toCharArray()){
            if(!stack.isEmpty() && c==stack.peek()){
                stack.pop();    
            }else{
                stack.push(c);
            }
        }
        return stack.size()==0 ? 1:0;
    }
}