class Solution {
    public int coinChange(int[] coins, int C) {
        int[][] dp = new int[coins.length][C+1];
        for(int[] row:dp)Arrays.fill(row,-1);
        int ans =help(0,coins,C,dp);
        return ans>=100000?-1:ans;
    }
    public int help(int i,int[] arr, int C,int[][] dp){
        if(C==0)return 0;
        if(i==arr.length)return 100000;
        if(dp[i][C]!=-1)return dp[i][C];
        int skip = help(i+1,arr,C,dp);
        int take=100000;
        if(arr[i]<=C){
            take = 1+ help(i,arr,C-arr[i],dp);
        }
        return dp[i][C]=Math.min(take,skip);
    } 
}