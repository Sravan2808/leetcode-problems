class Solution {
    private int dp[][];
    private int solve(int idx,int n,int price[]){
        
        if(idx==0) return price[0]*n;
        if(dp[idx][n]!=-1) return dp[idx][n];
        int notTaken = 0 + solve(idx-1,n,price);
        int rodLength = idx+1;
        int taken = Integer.MIN_VALUE;
        if(rodLength<=n) taken=price[idx]+solve(idx,n-rodLength,price);
        
        return dp[idx][n] = Math.max(taken,notTaken);
    }
    public int cutRod(int[] price) {
        // code here
        int n = price.length;
        dp = new int[n][n+1];
        for(int[] row : dp) Arrays.fill(row,-1);
        return solve(n-1,n,price);
    }
}