class Solution {

    public int solution(int n) {
        int old1 = 1;
        int old2 = 0;
        int current = 0;
        
        for(int i=2; i<=n; i++){
            current = (old1+old2)%1234567;
            old2=old1;
            old1=current;
        }
        return current;
    }
}