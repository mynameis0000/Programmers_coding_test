import java.util.*;

class Solution {
    public int[] solution(int rows, int columns, int[][] queries) {
        List<Integer> answer = new ArrayList<>();
        int[][] map = getMap(rows, columns);
        
        
        for(int[] querie : queries){
            answer.add(find(querie, map));
        }
    
        return answer.stream().mapToInt(i->i).toArray();
    }
    
    //queries 1개씩 받기
    public int find(int[] querie, int[][] map){
        int x1 = querie[0] - 1;
        int y1 = querie[1] - 1;
        int x2 = querie[2] - 1;
        int y2 = querie[3] - 1;
        
        //시계방향으로 돌리기.
        int temp = map[x1][y1];
        int min = temp;
        
        for(int r=x1; r<x2; r++){
            map[r][y1] = map[r+1][y1];
            min = Math.min(min, map[r][y1]);
        }
        
        for(int c=y1; c<y2; c++){
            map[x2][c] = map[x2][c+1];
            min = Math.min(min, map[x2][c]);
        }
        
        for (int r = x2; r > x1; r--) {
            map[r][y2] = map[r-1][y2];
            min = Math.min(min, map[r][y2]);
        }

        // 3-4. [윗변] 오른쪽으로 밀기 (행은 x1 고정)
        for (int c = y2; c > y1 + 1; c--) {
            map[x1][c] = map[x1][c-1];
            min = Math.min(min, map[x1][c]);
        }
        
        map[x1][y1 + 1] = temp;
        return min;
    }
    
    public int[][] getMap(int rows, int columns){
        int num=1;
        int[][] map = new int[rows][columns];
        
        for(int r=0; r<rows; r++){
            for(int c=0; c<columns; c++){
                map[r][c] = num++;
            }
        }
        return map;
    }
}