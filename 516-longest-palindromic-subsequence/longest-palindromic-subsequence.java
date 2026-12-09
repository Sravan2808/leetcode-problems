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
        dp = new int[s1][s2];
        for(int[] row : dp) Arrays.fill(row,-1);
        return solve(s,rev,s1-1,s2-1);
    }
}