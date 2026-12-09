class Solution {
    private int dp[][];
    private int solve(String s,String rev,int s1,int s2){
        // Base Case
        if(s1<0 || s2<0) return 0;

        if(dp[s1][s2]!=-1) return dp[s1][s2];

        // Match
        if(s.charAt(s1)==rev.charAt(s2)) return dp[s1][s2] = 1+solve(s,rev,s1-1,s2-1);

        // Not Match
        return dp[s1][s2] = 0+Math.max(solve(s,rev,s1-1,s2),solve(s,rev,s1,s2-1));
    }
    public int longestPalindromeSubseq(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        int s1 = s.length();
        int s2 = rev.length();
        dp = new int[s1+1][s2+1];
        // for(int[] row : dp) Arrays.fill(row,-1);

        for(int i=0;i<s1;i++) dp[i][0] = 0;
        for(int i=0;i<s2;i++) dp[0][i] = 0;

        for(int i=1;i<=s1;i++){
            for(int j=1;j<=s2;j++){
                if(s.charAt(i-1)==rev.charAt(j-1)) 
                    dp[i][j] = 1+dp[i-1][j-1];
                else dp[i][j] = 0 + Math.max(dp[i-1][j],dp[i][j-1]);
            }
        }

        return dp[s1][s2];

        // return solve(s,rev,s1-1,s2-1);
    }
}