class Solution {
    public int climbStairs(int n) {
        if(n<=3)return n;
        int prev2 = 2;
        int prev = 3;
        int curr=0;
        for(int i=3;i<n;i++){
            curr = prev2+prev;
            prev2 = prev;
            prev = curr;
        }
    return curr;
    }
}