class Solution {
    private int dp[][];
    private boolean isAllStars(String p,int j){
        for(int i=0;i<=j;i++) if(p.charAt(i)!='*') return false;
        return true;
    }
    private boolean solve(int i,int j,String s,String p){

        // Base Case condition
        if(i<0 && j<0) return true;
        if(i>=0 && j<0) return false;
        if(i<0 && j>=0) return isAllStars(p,j);

        if(dp[i][j]!=-1) return dp[i][j] == 1;

        // if(s.charAt(i)==p.charAt(j))
        if(s.charAt(i)==p.charAt(j) || p.charAt(j)=='?'){
            dp[i][j]=solve(i-1,j-1,s,p)?1:0;
            return dp[i][j] == 1;
        }
        if(p.charAt(j)=='*'){
            dp[i][j] = (solve(i-1,j,s,p) || solve(i,j-1,s,p))?1:0;
            return dp[i][j] == 1;
        }
        
        dp[i][j] = 0;
        return false;
    }
    public boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();
        dp = new int[n][m];
        for(int[] row : dp) Arrays.fill(row,-1);
        return solve(n-1,m-1,s,p);
    }
}