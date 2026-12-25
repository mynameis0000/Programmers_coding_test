//10:34

// [0, 0, 0, 0, 0], 
// [0, 0, 1, 0, 3], 
// [0, 2, 5, 0, 1], 
// [4, 2, 4, 4, 2], 
// [3, 5, 1, 3, 1]
import java.util.*;

class Solution {
    public int solution(int[][] board, int[] moves) {
 
        Stack<Integer> stack = new Stack<>();
        int count = 0;
        for(int row : moves){
            int col = getCol(board, row-1);
            int doll = board[col][row-1];
            if(doll==0) {
                continue;
            }
            board[col][row-1] = 0;
            if(!stack.isEmpty() && doll==stack.peek()){
                count+=2;
                stack.pop();
            }
            else{
                stack.push(doll);
            }
        }
        return count;
    }

    public int getCol(int[][] board, int row){
        for(int i=0; i<board.length; i++){
            if(board[i][row]!=0) {
                return i;
            }
        }
        return 0;
    }
}